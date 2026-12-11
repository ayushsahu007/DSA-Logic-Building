package Intermediate_A;

import Intermediate_A.dto.Person;

import java.util.Arrays;
import java.util.List;

//Calculate The average age of a List of Person Objects
public class AverageAgeExample {
    public static void main(String[] args) {
        List<Person> people = Arrays.asList(
                new Person("Alice",25),
                new Person("Bob",26),
                new Person("Charlie",28),
                new Person("David",35)
        );

       double age = people.stream()
                .mapToInt(Person::getAge)
                .average()
                .orElse(0.0);
        System.out.println(age);

    }
}
