package org.practice.milkteaorderbackend;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("org.practice.milkteaorderbackend.mapper")
public class MilkTeaOrderBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(MilkTeaOrderBackendApplication.class, args);
    }

}
