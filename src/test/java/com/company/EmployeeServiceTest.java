package com.company;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EmployeeServiceTest {


    @Test
    void testCalculateAverage(){
        Employee empFirst=new Employee(1,"A","B",50000.0,10);
        Employee empSecond=new Employee(1,"J","D",50000.0,10);

        List<Employee> sub=Arrays.asList(empFirst, empSecond);
        EmployeeService employeeService=new EmployeeService();
        double average=employeeService.calculateAverage(sub);
        assertEquals(50000.0,average);
    }

    @Test
    void testCalculateAverageWithEmptyList(){
        List<Employee> sub=new ArrayList<>();
        EmployeeService employeeService=new EmployeeService();
        double average=employeeService.calculateAverage(sub);
        assertEquals(0.0,average);
    }


}
