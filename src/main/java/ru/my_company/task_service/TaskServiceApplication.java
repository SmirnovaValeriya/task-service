package ru.my_company.task_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import ru.my_company.task_service.service.Printer;

@SpringBootApplication
public class TaskServiceApplication {

	public static void main(String[] args) {
	ApplicationContext context = SpringApplication.run(TaskServiceApplication.class, args);
        Printer bean = context.getBean(Printer.class);
        bean.getCurrentTime();
    }
}
