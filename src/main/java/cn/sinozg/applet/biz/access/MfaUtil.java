package cn.sinozg.applet.biz.access;

import cn.sinozg.applet.common.exception.AppException;
import cn.sinozg.applet.common.utils.SpringUtil;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.common.BitArray;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.warrenstrange.googleauth.GoogleAuthenticator;
import com.warrenstrange.googleauth.GoogleAuthenticatorConfig;
import com.warrenstrange.googleauth.GoogleAuthenticatorKey;
import com.warrenstrange.googleauth.GoogleAuthenticatorQRGenerator;
import com.warrenstrange.googleauth.ICredentialRepository;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.imageio.ImageIO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.binary.Base64;

/**
 *
 * @author xieyubin
 * @since 2026-11-11 20:00:22
 */
@Slf4j
public class MfaUtil {

    /** AES-256 */
    private static final int KEY_SIZE = 256;
    /** 谷歌授权 **/
    private static GoogleAuthenticator auth;
    /** GCM 推荐 IV 长度 12 字节 */
    private static final int IV_LENGTH_BYTE = 12;
    /** 加密类型 */
    private static final String ALGORITHM = "AES";
    /** 认证标签 128 位 */
    private static final int TAG_LENGTH_BIT = 128;
    /** ISSUER */
    private static final String ISSUER = "118421056362280726";

    /** 盐 */
    private static final String TRANSFORMATION = "AES/GCM/NoPadding";

    /**
     * 生成随机 AES 密钥，返回 Base64 字符串
     * @return  密钥
     * @throws Exception 异常
     */
    public static String generateKey() throws Exception {
        KeyGenerator keyGen = KeyGenerator.getInstance(ALGORITHM);
        keyGen.init(KEY_SIZE);
        return Base64.encodeBase64String(keyGen.generateKey().getEncoded());
    }

    /**
     * 加密：返回 Base64(IV + 密文含标签)
     * @param plaintext 文本
     * @param base64Key 密钥
     * @return 加密返回
     */
    public static String encrypt(String plaintext, String base64Key) {
        byte[] iv = new byte[IV_LENGTH_BYTE];
        new SecureRandom().nextBytes(iv);
        byte[] ciphertext = doFinal(iv, plaintext.getBytes(StandardCharsets.UTF_8), base64Key, false);
        byte[] combined = new byte[IV_LENGTH_BYTE + ciphertext.length];
        System.arraycopy(iv, 0, combined, 0, IV_LENGTH_BYTE);
        System.arraycopy(ciphertext, 0, combined, IV_LENGTH_BYTE, ciphertext.length);
        return Base64.encodeBase64String(combined);
    }

    /**
     * 解密：输入 Base64(IV + 密文含标签)，返回明文
     * @param combinedBase64 信息
     * @param base64Key 密钥
     * @return 解码后的信息
     */
    public static String decrypt(String combinedBase64, String base64Key) {
        byte[] combined = Base64.decodeBase64(combinedBase64);
        if (combined.length <= IV_LENGTH_BYTE) {
            throw new IllegalArgumentException("密文格式不正确");
        }
        byte[] iv = new byte[IV_LENGTH_BYTE];
        System.arraycopy(combined, 0, iv, 0, IV_LENGTH_BYTE);
        byte[] ciphertext = new byte[combined.length - IV_LENGTH_BYTE];
        System.arraycopy(combined, IV_LENGTH_BYTE, ciphertext, 0, ciphertext.length);
        byte[] plaintext = doFinal(iv, ciphertext, base64Key, true);
        return new String(plaintext, StandardCharsets.UTF_8);
    }

    /**
     * 创建 qrcode
     * @param userId 用户ID
     * @param heightWidth 高度和长度
     * @return 二维码信息
     */
    public static String createQrCode(String userId, int heightWidth){
        GoogleAuthenticatorKey credentials = authInstance().createCredentials(userId);
        String qrInfo = GoogleAuthenticatorQRGenerator.getOtpAuthTotpURL(ISSUER, userId, credentials);
        QRCodeWriter writer = new QRCodeWriter();
        try (ByteArrayOutputStream os = new ByteArrayOutputStream()){
            BitMatrix bitMatrix = writer.encode(qrInfo, BarcodeFormat.QR_CODE, heightWidth, heightWidth);
            BufferedImage image = toBufferedImage(bitMatrix);
            ImageIO.write(image, "png", os);
            return "data:image/jpeg;base64," + Base64.encodeBase64String(os.toByteArray());
        } catch (Exception e){
            log.error("生成二维码失败，", e);
            throw new AppException("生成二维码失败！");
        }
    }

    /**
     * 验证MFA
     * @param secretKey 密钥
     * @param code 验证码
     * @return 是否成功
     */
    public static boolean authorize(String secretKey, int code){
        return authInstance().authorize(secretKey, code);
    }

    /**
     * 加密解密
     * @param src iv
     * @param input 输入
     * @param key 密钥
     * @param decrypt 是否解密
     * @return 加密信息
     */
    private static byte[] doFinal(byte[] src, byte[] input, String key, boolean decrypt) {
        byte[] keyBytes = Base64.decodeBase64(key);
        SecretKeySpec keySpec = new SecretKeySpec(keyBytes, ALGORITHM);
        try {
            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            GCMParameterSpec gcmSpec = new GCMParameterSpec(TAG_LENGTH_BIT, src);
            cipher.init(decrypt ? Cipher.DECRYPT_MODE : Cipher.ENCRYPT_MODE, keySpec, gcmSpec);
            return cipher.doFinal(input);
        } catch (Exception e) {
            String name = decrypt ? "Decrypt" : "Encrypt";
            log.error(" {} exception:", name, e);
            throw new AppException("{0}失败！", name);
        }
    }

    /**
     * 获取到实例对象
     * @return 实例
     */
    private static synchronized GoogleAuthenticator authInstance() {
        if (auth == null) {
            GoogleAuthenticatorConfig config = new GoogleAuthenticatorConfig
                    .GoogleAuthenticatorConfigBuilder()
                    //设置容忍度最小
                    .setWindowSize(1)
                    .build();
            auth = new GoogleAuthenticator(config);
            ICredentialRepository credential = SpringUtil.getBean(ICredentialRepository.class);
            auth.setCredentialRepository(credential);
        }
        return auth;
    }

    private static BufferedImage toBufferedImage(BitMatrix matrix) {
        int width = matrix.getWidth();
        int height = matrix.getHeight();
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_BYTE_BINARY);
        int onColor = 0xFF000000;
        int offColor = 0xFFFFFFFF;
        int[] rowPixels = new int[width];
        BitArray row = new BitArray(width);
        for (int y = 0; y < height; y++) {
            row = matrix.getRow(y, row);
            for (int x = 0; x < width; x++) {
                rowPixels[x] = row.get(x) ? onColor : offColor;
            }
            image.setRGB(0, y, width, 1, rowPixels, 0, width);
        }
        return image;
    }
}
