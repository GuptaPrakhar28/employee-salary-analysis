package com.company;

import java.util.ArrayList;
import java.util.List;

public class Employee {

    int id;
    String firstName;
    String lastName;
    double salary;
    Integer managerId;

    List<Employee> subordinates = new ArrayList<>();

    public Employee(int id, String firstName, String lastName, double salary, Integer managerId) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
        this.managerId = managerId;
    }

    public String getName() {
        return firstName + lastName;
    }

}
