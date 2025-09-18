package com.chapter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class GestionUsuarioApplication {

    public static void main(String[] args) {
        SpringApplication.run(GestionUsuarioApplication.class, args);
    }
}
