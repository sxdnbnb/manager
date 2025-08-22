package com.example.work3;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.work3.mapper")
public class Work3Application {

    public static void main(String[] args) {
        SpringApplication.run(Work3Application.class, args);
    }

}
