package org.springdddmodulth;

import org.springdddmodulth.shared.infrastructure.EventPublisher;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringDddModulthApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringDddModulthApplication.class, args);
    }

    @Bean
    public EventPublisher eventPublisher(ApplicationEventPublisher publisher) {
        return new EventPublisher(publisher);
    }

}
