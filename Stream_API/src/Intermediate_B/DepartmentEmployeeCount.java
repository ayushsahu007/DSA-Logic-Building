package Intermediate_B;

import Intermediate_B.dto.Employee;

import java.util.*;
import java.util.stream.Collectors;

//Find all Department with more than 2 Employee
public class DepartmentEmployeeCount {
    public static void main(String[] args) {

        List<Employee> employee = Arrays.asList(
                new Employee(1,"Jhon","HR",4000),
                new Employee(2,"Alice","IT",90000),
                new Employee(3,"Bob","Sales",50000),
                new Employee(4,"Charlie","Finance",200000),
                new Employee(5,"David","HR",4400),
                new Employee(6,"Elie","HR",4500)
        );

        /*
        IT = 3,
        HR = 2,
        Finance = 2
         */

    Map<String,Long> collect =  employee.stream()
                      .collect(Collectors.groupingBy(Employee::getDepartment
                      ,Collectors.counting()
                      ));
    System.out.println(collect);




    /*
    departmentCount.entrySet() = {
    ("IT" -> 3).
    ("HR" -> 2),
    ("SALES" -> 2)
    }
     */

 List<Map.Entry<String,Long>> list =  collect.entrySet().stream()
            .filter(e -> e.getValue() > 2)
            .toList();
        System.out.println(list);

        System.out.println("------------------------------------");
        //Another way
        List<String> map =  collect.entrySet().stream()
                .filter(e -> e.getValue() > 2)
                .map(Map.Entry::getKey)
                .toList();
        System.out.println(list);
        System.out.println("-------------------------------");
        //Combine both
      List<String> combine =  employee.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment
                        ,Collectors.counting()
                ))
                .entrySet().stream()
                .filter(e -> e.getValue() > 2)
                .map(Map.Entry::getKey)
                .toList();
        System.out.println(combine);

    }


}
