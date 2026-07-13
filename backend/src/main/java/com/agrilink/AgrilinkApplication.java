package com.agrilink;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableCaching
@EnableAsync
@EnableScheduling
public class AgrilinkApplication {
    public static void main(String[] args) {
        SpringApplication.run(AgrilinkApplication.class, args);
        System.out.println("===========================================");
        System.out.println("  AgriLink - AI Agriculture Marketplace   ");
        System.out.println("  Server running at http://localhost:8080  ");
        System.out.println("===========================================");
    }
}
