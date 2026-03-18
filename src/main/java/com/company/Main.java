package com.company;


public class Main {
    public static void main(String[] args) throws Exception {
        EmployeeService employeeService = new EmployeeService();

        employeeService.loadFile("employee.csv");
        System.out.println("--CHECK SALARY--");

        employeeService.checkSalary();

        System.out.println("--CHECK DEPTH--");
        employeeService.checkHierarchyDepth(employeeService.getCEO(), 0);


    }
}