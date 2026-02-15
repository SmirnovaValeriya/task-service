package ru.my_company.task_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalTime;

@Component
public class Printer {
    private MessageService messageService;
    private TimeService timeService;

    @Autowired
    public Printer(MessageService messageService, TimeService timeService) {
        this.messageService = messageService;
        this.timeService = timeService;
    }

    public void getCurrentTime() {
        LocalTime localTime = LocalTime.now();
        System.out.println("Текущее время: " + localTime);
    }
}
