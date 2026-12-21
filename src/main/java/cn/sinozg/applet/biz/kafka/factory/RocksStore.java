/*
 * Copyright (C) 2020-2026, Xie YuBin
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package cn.sinozg.applet.biz.kafka.factory;

import cn.sinozg.applet.biz.kafka.vo.model.KafkaMessageParams;
import cn.sinozg.applet.common.constant.Constants;
import cn.sinozg.applet.common.function.ConsumerException;
import cn.sinozg.applet.common.properties.AppProperties;
import cn.sinozg.applet.common.utils.JsonUtils;
import cn.sinozg.applet.common.utils.SpringUtil;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.rocksdb.ColumnFamilyDescriptor;
import org.rocksdb.ColumnFamilyHandle;
import org.rocksdb.ColumnFamilyOptions;
import org.rocksdb.DBOptions;
import org.rocksdb.Options;
import org.rocksdb.RocksDB;
import org.rocksdb.RocksIterator;
import org.rocksdb.WriteBatch;
import org.rocksdb.WriteOptions;

/**
 * RocksDB 存储<br/>
 * 需要加入 --enable-native-access=ALL-UNNAMED
 * @author xieyubin
 * @since 2026-12-19 20:25:09
 */
@Slf4j
public class RocksStore {

    private RocksStore() {
    }

    private static final int GET_KEYS_BATCH_SIZE = 10000;

    /** 数据库列族(表)集合**/
    private static final ConcurrentMap<String, ColumnFamilyHandle> COLUMN_FAMILY_HANDLE_MAP = new ConcurrentHashMap<>();

    /**
     * 实例对象
     */
    private static class Holder {
        private static final RocksDB INSTANCE = initRocksDB();
    }

    /**
     * 初始化 RocksDB
     * @return RocksDB 对象
     */
    private static RocksDB initRocksDB() {
        RocksDB rocksDb = null;
        try {
            //RocksDB文件目录
            AppProperties app = SpringUtil.getBean(AppProperties.class);
            String rocksDbPath = app.getRocksPath();
            RocksDB.loadLibrary();
            Options options = new Options();
            // 如果数据库不存在则创建
            options.setCreateIfMissing(true);
            // 初始化所有已存在列族
            List<byte[]> cfArr = RocksDB.listColumnFamilies(options, rocksDbPath);
            // ColumnFamilyDescriptor集合
            List<ColumnFamilyDescriptor> descriptorList = new ArrayList<>();
            if (CollectionUtils.isNotEmpty(cfArr)) {
                for (byte[] cf : cfArr) {
                    descriptorList.add(new ColumnFamilyDescriptor(cf, new ColumnFamilyOptions()));
                }
            } else {
                descriptorList.add(new ColumnFamilyDescriptor(RocksDB.DEFAULT_COLUMN_FAMILY, new ColumnFamilyOptions()));
            }
            DBOptions dbOptions = new DBOptions();
            dbOptions.setCreateIfMissing(true);
            List<ColumnFamilyHandle> handlesList = new ArrayList<>();
            rocksDb = RocksDB.open(dbOptions, rocksDbPath, descriptorList, handlesList);
            for (int i = 0; i < descriptorList.size(); i++) {
                String cfName = new String(descriptorList.get(i).getName(), StandardCharsets.UTF_8);
                COLUMN_FAMILY_HANDLE_MAP.put(cfName, handlesList.get(i));
            }
            log.info("RocksDB init success!! path:{}，cfNames:{}", rocksDbPath, COLUMN_FAMILY_HANDLE_MAP.keySet());
        } catch (Exception e) {
            log.error("RocksDB init failure!! error:{}", e.getMessage());
        }
        return rocksDb;
    }

    /**
     * 增（批量）
     * @param map 参数
     */
    public static void batchPut(Map<String, String> map) {
        batchExecute(c -> {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                c.put(entry.getKey().getBytes(), entry.getValue().getBytes());
            }
        });
    }

    /**
     * 批量删除
     * @param keys
     */
    public static void batchDelete(List<String> keys) {
        batchExecute(c -> {
            for (String key : keys) {
                c.delete(key.getBytes());
            }
        });
    }

    /**
     * 批量处理
     * @param consumer 函数
     */
    private static void batchExecute (ConsumerException<WriteBatch> consumer){
        try (WriteOptions writeOptions = new WriteOptions();
                WriteBatch writeBatch = new WriteBatch()) {
            consumer.accept(writeBatch);
            Holder.INSTANCE.write(writeOptions, writeBatch);
        } catch (Exception e) {
            // 异常概率非常低，修改为不用检测的异常
            throw new RuntimeException(e);
        }
    }

    /**
     * 扫描到达延期时限的消息
     * @return 消息
     */
    public static List<KafkaMessageParams<?>> scanTodoMsg() {
        long currMillis = System.currentTimeMillis();
        List<KafkaMessageParams<?>> list = new ArrayList<>();
        try (RocksIterator iterator = Holder.INSTANCE.newIterator()) {
            int i = 0;
            for (iterator.seekToFirst(); iterator.isValid() && i < GET_KEYS_BATCH_SIZE; iterator.next(), i++) {
                if (before(iterator.key(), currMillis)) {
                    break;
                }
                String v = new String(iterator.value());
                KafkaMessageParams<?> dto = JsonUtils.kafkaPojo(v, KafkaMessageParams.class);
                list.add(dto);
            }
        } catch (Exception ignored) {
        }
        return list;
    }

    /**
     * 日期在当前时间之前
     * @param x          key
     * @param currMillis 当前毫秒数
     * @return 日期在当前时间之前
     */
    private static boolean before(byte[] x, long currMillis) {
        String key = new String(x);
        String delayTime = StringUtils.substringAfterLast(key, Constants.AT);
        return currMillis < Long.parseLong(delayTime);
    }
}
