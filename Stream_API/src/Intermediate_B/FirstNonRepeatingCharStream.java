package Intermediate_B;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;


//Find First Non - Repeating Character in String
public class FirstNonRepeatingCharStream {
    public static void main(String[] args) {
        String str = "swiss";

        Optional<Map.Entry<Character, Long>> first = str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                )).entrySet().stream()
                .filter(e -> e.getValue() == 1)
                .findFirst();

        System.out.println(first);
        System.out.println("--------");

        //Using LinkedHashmap
        Optional<Map.Entry<Character, Long>> collect = str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                         LinkedHashMap::new,
                        Collectors.counting()
                )).entrySet().stream()
                .filter(entry -> entry.getValue() == 1)
                .findFirst();

        System.out.println(collect);

    }
}
