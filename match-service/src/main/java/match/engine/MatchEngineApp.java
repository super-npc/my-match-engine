package match.engine;

import java.time.Duration;

import bronya.admin.base.common.util.MyLogUtil;
import org.dromara.autotable.springboot.EnableAutoTable;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringApplicationRunListener;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import bronya.admin.model.annotation.AmisScan;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@AmisScan({"bronya", "match.engine"})
@MapperScan({"bronya.**.mapper", "match.engine.**.mapper"})
@EnableAutoTable(basePackages = {"bronya", "olive", "match.engine"})
@SpringBootApplication
@RequiredArgsConstructor
// @EnableMySchedule
public class MatchEngineApp {

    static void main(String[] args) {
        Class<MatchEngineApp> mainClass = MatchEngineApp.class;
        MyLogUtil.setLogPath(mainClass);
        SpringApplication.withHook(springApplication -> new SpringApplicationRunListener() {
            @SneakyThrows
            @Override
            public void ready(ConfigurableApplicationContext context, Duration timeTaken) {

            }

            @Override
            public void started(ConfigurableApplicationContext context, Duration timeTaken) {
                SpringApplicationRunListener.super.started(context, timeTaken);
                log.info("--程序启动完成");
            }
        }, () -> {
            SpringApplication.run(mainClass, args);
        });
    }
}