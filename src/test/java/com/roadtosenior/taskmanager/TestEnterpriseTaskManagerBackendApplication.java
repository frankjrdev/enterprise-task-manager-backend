package com.roadtosenior.taskmanager;

import org.springframework.boot.SpringApplication;

public class TestEnterpriseTaskManagerBackendApplication {

    public static void main(String[] args) {
        SpringApplication.from(EnterpriseTaskManagerBackendApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
