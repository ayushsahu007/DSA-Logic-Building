package Hard_A;

import Hard_A.dto.Employee;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
//Find the Most Common FIrst Letter Among all Employee Names
public class MostCommonFirstLetter {
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee(1, "Jhon", "IT", 462642),
                new Employee(2, "Alice", "HR", 462642),
                new Employee(3, "Bob", "SALES", 462642),
                new Employee(4, "Charle", "FINANCE", 462642),
                new Employee(5, "Devid", "IT", 462642),
                new Employee(6, "Alite", "HR", 462642),
                new Employee(7, "Jamesh", "HR", 462642),
                new Employee(8, "Anderson", "IT", 462642)
        );

        Map<Character, Long> map = employees.stream()
                .map(e -> e.getName().charAt(0))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

              System.out.println(map);
        System.out.println("-----------------------------------");

        Optional<Map.Entry<Character, Long>> max = map.entrySet().stream()
                .max(Map.Entry.comparingByValue());

        System.out.println(max);

        System.out.println("--Combine----------");
        Optional<Map.Entry<Character, Long>> maxLetter = employees.stream()
                .map(e -> e.getName().charAt(0))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                        .entrySet().stream().max(Map.Entry.comparingByValue());

        System.out.println(maxLetter);




    }
}
