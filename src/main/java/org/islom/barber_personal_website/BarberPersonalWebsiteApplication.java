package org.islom.barber_personal_website;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class BarberPersonalWebsiteApplication {

    public static void main(String[] args) {
        SpringApplication.run(BarberPersonalWebsiteApplication.class, args);
    }

}
