package com.roadtosenior.taskmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class EnterpriseTaskManagerBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(EnterpriseTaskManagerBackendApplication.class, args);
    }

}