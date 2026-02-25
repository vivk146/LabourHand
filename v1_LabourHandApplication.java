package com.labourhand;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.labourhand"})
public class LabourHandApplication {

    public static void main(String[] args) {
        SpringApplication.run(LabourHandApplication.class, args);
    }

}