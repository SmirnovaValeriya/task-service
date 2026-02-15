package ru.my_company.task_service.service;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig{
    @Bean
    public TimeService timeService(){
        return new TimeService();
    }
}
