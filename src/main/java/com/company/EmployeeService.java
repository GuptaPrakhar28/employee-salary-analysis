package com.company;

import java.io.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmployeeService {

    Map<Integer, Employee> employeesMap = new HashMap<>();

    // Method to read the file
    public void loadFile(String filePath) throws Exception {

        BufferedReader br = new BufferedReader(new FileReader(filePath));
        String line ;

        while ((line = br.readLine()) != null) {
            String[] employeeData = line.split(",");
            int id = Integer.parseInt(employeeData[0]);
            String firstName = employeeData[1];
            String lastName = employeeData[2];
            double salary = Double.parseDouble(employeeData[3]);
            Integer managerId = null;
            if (employeeData.length > 4) {
                managerId = Integer.parseInt(employeeData[4]);
            }
            Employee employee = new Employee(id, firstName, lastName, salary, managerId);
            employeesMap.put(id, employee);
        }
        br.close();
        for (Employee employee : employeesMap.values()) {
            if (employee.managerId != null) {
                Employee manager = employeesMap.get(employee.managerId);
                manager.subordinates.add(employee);
            }
        }
    }

    // Method to check the salary of managers
    public void checkSalary() {
        for (Employee manager : employeesMap.values()) {
            if (!manager.subordinates.isEmpty()) {

                double avg = calculateAverage(manager.subordinates);
                double min = 1.2 * avg;
                double max = 1.5 * avg;
                if (manager.salary < min) {
                    System.out.println("Manager " + manager.getName() + " has salary less than 20% of average salary of subordinates");
                } else if (manager.salary > max) {
                    System.out.println("Manager " + manager.getName() + " has salary more than 50% of average salary of subordinates");
                }

            }
        }
    }

    // Method to calculate the average salary of subordinates
    public double calculateAverage(List<Employee> subs) {
        if (subs == null || subs.isEmpty()) return 0;
        double sum = 0;
        for (Employee e : subs) {
            sum += e.salary;
        }
        return sum / subs.size();
    }

    // Method to find the CEO of the company
    public Employee getCEO() {
        for (Employee employee : employeesMap.values()) {
            if (employee.managerId == null) {
                return employee;
            }
        }
        return null;
    }

    // Method to check the hierarchy depth of the company
    public void checkHierarchyDepth(Employee employee, int depth) {
        if (depth > 4) {
            System.out.println(employee.getName() + "Hierarchy depth is more than 4 levels" + (depth - 4));
        }
        for (Employee subordinate : employee.subordinates) {
            checkHierarchyDepth(subordinate, depth + 1);
        }
    }


}