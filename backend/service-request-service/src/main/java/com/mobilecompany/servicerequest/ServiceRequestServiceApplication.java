package com.mobilecompany.servicerequest;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(scanBasePackages = "com.mobilecompany")
@EnableFeignClients(basePackages = "com.mobilecompany")
@MapperScan("com.mobilecompany.servicerequest.repository")
public class ServiceRequestServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ServiceRequestServiceApplication.class, args);
    }
}
