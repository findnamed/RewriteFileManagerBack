package com.starless.filemanagerbackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableScheduling;

//启用swagger
@SpringBootApplication
@EnableScheduling
@EnableAspectJAutoProxy
public class FileManagerBackEndApplication {

    public static void main(String[] args) {
        SpringApplication.run(FileManagerBackEndApplication.class, args);
    }

}
