package cn.sinozg.applet;

import cn.sinozg.applet.common.annotation.EnableOptLog;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * 系统启动
 * @author xieyubin
 * @since 2025-05-15 22:16:34
 */
@Slf4j
@EnableOptLog
@EnableScheduling
@MapperScan("cn.sinozg.applet.**.mapper")
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class PocApplication extends SpringBootServletInitializer {

    static void main(String[] args) {
        SpringApplication.run(PocApplication.class, args);
        log.info("🍎🍎🍎🍎🍎🍎   项目启动成功   🍎🍎🍎🍎🍎🍎");
        Runtime.getRuntime().addShutdownHook(new Thread(() -> log.info("🍎🍎🍎🍎🍎🍎   项目服务关闭   🍎🍎🍎🍎🍎🍎")));
    }

    @Override
    protected @NonNull SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(PocApplication.class);
    }
}
