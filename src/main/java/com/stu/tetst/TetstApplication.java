package com.stu.tetst;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.stu.tetst.mapper")
public class TetstApplication {

    public static void main(String[] args) {
        SpringApplication.run(TetstApplication.class, args);
    }

}
