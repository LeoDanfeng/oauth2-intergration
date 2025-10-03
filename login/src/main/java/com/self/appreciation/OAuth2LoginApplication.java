package com.self.appreciation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

/**
 * OAuth2 Log In application.
 *
 * @author Joe Grandja
 */
@SpringBootApplication
@EnableMethodSecurity
public class OAuth2LoginApplication {

    public static void main(String[] args) {
        SpringApplication.run(OAuth2LoginApplication.class, args);
    }

}