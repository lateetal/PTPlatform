package com.ptp.ptplatform;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@MapperScan("com.ptp.ptplatform.mapper")
public class PtPlatformApplication {
    public static void main(String[] args) {
        SpringApplication.run(PtPlatformApplication.class, args);
    }

}
