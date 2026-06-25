package org.ar.model;

public class Employee {
    private  int empid;
    private String empname;
    private double salary;
    public  Employee(){

    }

    public int getEmpid() {
        return empid;
    }

    public void setEmpid(int empid) {
        this.empid = empid;
    }

    public String getEmpname() {
        return empname;
    }

    public void setEmpname(String empname) {
        this.empname = empname;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
    //Providing the Method For Desplaing The Method
    public  void getemployeeDetails(){
        System.out.println("EmployeeId: "+empid);
        System.out.println("EmployeeName: "+empname);
        System.out.println("EmployeeSalary: "+salary);
    }
}
