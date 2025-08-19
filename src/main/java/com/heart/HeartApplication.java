package com.heart;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class HeartApplication {

    public static void main(String[] args) {
        SpringApplication.run(HeartApplication.class, args);
    }

}
