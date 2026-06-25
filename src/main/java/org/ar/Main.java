package org.ar;

import org.ar.config.EmployeeConfig;
import org.ar.model.Employee;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(EmployeeConfig.class);
        Employee employee = (Employee) context.getBean("emp-1");
        employee.getemployeeDetails();
        System.out.println("******************************");
        Employee employee2 = (Employee) context.getBean("emp-2");
        employee2.getemployeeDetails();
    }
}