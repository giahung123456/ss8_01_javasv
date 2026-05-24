package com.example.ss8_01;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@EnableAspectJAutoProxy
@SpringBootApplication
public class Ss801Application {

    public static void main(String[] args) {
        SpringApplication.run(Ss801Application.class, args);
    }

}
