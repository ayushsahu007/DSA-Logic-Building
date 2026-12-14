package Intermediate_A;

import Intermediate_A.dto.Employee;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//Group employee by department and Calculate average salary
public class GroupByDepartment {
    public static void main(String[] args) {
        List<Employee> employee = Arrays.asList(
                new Employee(1,"Jhon","HR",4000),
                new Employee(2,"Alice","IT",90000),
                new Employee(3,"Bob","Sales",50000),
                new Employee(4,"Charlie","Finance",200000),
                new Employee(5,"David","HR",4400)
        );

        //Avg Salary by department
    Map<String,Double> collect =    employee.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment
                        ,Collectors.averagingDouble(Employee::getSalary)));

        System.out.println(collect);
    }

}
