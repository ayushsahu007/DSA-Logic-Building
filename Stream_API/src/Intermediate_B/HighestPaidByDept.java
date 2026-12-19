package Intermediate_B;

import Intermediate_B.dto.Employee;

import java.util.*;
import java.util.stream.Collectors;
//Find the Highest paid Employee in each department
public class HighestPaidByDept {
    public static void main(String[] args) {

        List<Employee> employee = Arrays.asList(
                new Employee(1,"Jhon","HR",4000),
                new Employee(2,"Alice","IT",90000),
                new Employee(3,"Bob","Sales",50000),
                new Employee(4,"Charlie","Finance",200000),
                new Employee(5,"David","HR",4400)
        );

       Map<String, Optional<Employee>> collect =  employee.stream()
                                               .collect(Collectors.groupingBy(
                                                       Employee::getDepartment
                                                       ,Collectors.maxBy(Comparator.comparing(Employee::getSalary))
                                               ));

        System.out.println(collect);

    }
}
