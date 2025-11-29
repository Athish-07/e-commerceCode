package com.example.ecommerce;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@SpringBootApplication(exclude = {SecurityAutoConfiguration.class})
public class EcommerceApplication {
	public static void main(String[] args) {

        Dotenv  dotenv =Dotenv.configure().directory("./").ignoreIfMalformed().ignoreIfMissing().load();
        if (dotenv.get("DB_URL")!=null){
            System.setProperty("DB_URL",dotenv.get("DB_URL"));
        }
        if (dotenv.get("DB_USER")!=null){
            System.setProperty("DB_USER",dotenv.get("DB_USER"));
        }
        if (dotenv.get("DB_PASS")!=null){
            System.setProperty("DB_PASS",dotenv.get("DB_PASS"));
        }
        SpringApplication.run(EcommerceApplication.class, args);
	}
}
