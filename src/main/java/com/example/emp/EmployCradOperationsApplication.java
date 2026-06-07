package com.example.emp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {
    "com.example.emp",
    "com.example.employeecrad"
})
@EnableJpaRepositories(basePackages = "com.example.employeecrad.repository")
@EntityScan(basePackages = "com.example.employeecrad.entity")
public class EmployCradOperationsApplication {
    public static void main(String[] args) {
        SpringApplication.run(EmployCradOperationsApplication.class, args);
    }
}