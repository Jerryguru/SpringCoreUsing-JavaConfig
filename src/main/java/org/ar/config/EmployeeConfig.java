package org.ar.config;

import org.ar.model.Employee;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration

public class EmployeeConfig {
    @Bean("emp-1")
    public Employee getEmp1(){
        Employee employee = new Employee();
        employee.setEmpid(101);
        employee.setEmpname("Param");
        employee.setSalary(987654d);
         return  employee ;
    }

    @Bean("emp-2")
    public Employee getEmp2(){
        Employee employee = new Employee();
        employee.setEmpid(102);
        employee.setEmpname("Paramesh");
        employee.setSalary(87654d);
        return  employee ;
    }
}
