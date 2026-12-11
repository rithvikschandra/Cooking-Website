package com.example.cooking;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class CookingWebsiteApplication extends SpringBootServletInitializer {
    public static void main(String[] args) {
        SpringApplication.run(CookingWebsiteApplication.class, args);
    }
    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(CookingWebsiteApplication.class);
    }
}
