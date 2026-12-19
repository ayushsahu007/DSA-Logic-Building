package Intermediate_B;

import Intermediate_B.dto.Employee;

import java.util.*;
import java.util.stream.Collectors;


//Find Department with Highest average salary
public class HighestAvgSalaryDept {
    public static void main(String[] args) {

        List<Employee> employee = Arrays.asList(
                new Employee(1,"Jhon","HR",4000),
                new Employee(2,"Alice","IT",90000),
                new Employee(3,"Bob","Sales",50000),
                new Employee(4,"Charlie","Finance",200000),
                new Employee(5,"David","HR",4400)
        );

             Map<String,Double> collect =     employee.stream()
                                   .collect(Collectors.groupingBy(
                                           Employee::getDepartment,
                                           Collectors.averagingDouble(Employee::getSalary)
                                           ));

        System.out.println(collect);

        //find max avg salary
       Map.Entry<String,Double> stringDoubleEntrty =  collect.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .orElseThrow();

        System.out.println(stringDoubleEntrty);
        System.out.println("---------------");
        //Merge Both
        Map.Entry<String,Double> stringDoubleEntrty1 = employee.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)
                ))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .orElseThrow();
        System.out.println(stringDoubleEntrty1);


    }
}
