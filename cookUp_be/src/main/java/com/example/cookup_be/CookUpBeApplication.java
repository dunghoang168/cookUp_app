package com.example.cookup_be;


import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CookUpBeApplication {
    public static void main(String[] args) {
        Dotenv dotenv = Dotenv.load();

        System.setProperty("spring.application.name", dotenv.get("SPRING_APPLICATION_NAME"));
        System.setProperty("spring.datasource.url", dotenv.get("DB_URL"));
        System.setProperty("spring.datasource.username", dotenv.get("DB_USERNAME"));
        System.setProperty("spring.datasource.password", dotenv.get("DB_PASSWORD"));
        System.setProperty("spring.datasource.driver-class-name", "com.microsoft.sqlserver.jdbc.SQLServerDriver");
        System.setProperty("spring.jpa.hibernate.ddl-auto", "update");
        System.setProperty("spring.jpa.show-sql", "true");

        SpringApplication.run(com.example.cookup_be.CookUpBeApplication.class, args);
    }
}