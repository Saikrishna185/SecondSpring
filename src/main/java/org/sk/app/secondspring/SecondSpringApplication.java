package org.sk.app.secondspring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SecondSpringApplication {
    
    public static void main(String[] args) {
        ApplicationContext ac = SpringApplication.run(SecondSpringApplication.class, args);
        Employee employee = ac.getBean(Employee.class);
        System.out.println(employee);
    }
    
}
