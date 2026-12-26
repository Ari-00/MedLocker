package com.medlocker;

import java.util.TimeZone;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MedLockerApplication {
    public static void main(String[] args) {
        // PostgreSQL JDBC sends the JVM timezone during connection startup.
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        var app = new SpringApplication(MedLockerApplication.class);
        if ("true".equalsIgnoreCase(System.getenv("RENDER"))) {
            app.setAdditionalProfiles("render");
        }
        app.run(args);
    }
}
