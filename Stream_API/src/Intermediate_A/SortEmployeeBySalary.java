package Intermediate_A;

import Intermediate_A.dto.Employee;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
//Sort List of Employee by Salary
public class SortEmployeeBySalary {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(101,"Alice",5000),
                new Employee(102,"Bob",340230),
                new Employee(103,"David",84232),
                new Employee(104,"Jhon",536161)
        );

     List<Employee> list =   employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .toList();

        System.out.println(list);
    }
}
