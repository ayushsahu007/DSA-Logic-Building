package Intermediate_B;


import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

//Find Most Frequent Character in String
public class MostFrequentChar {
    public static void main(String[] args) {
        String input = "Banana";
        //"banana -> ['b','a','n','a','n','a']

        Map<Character, Long> collect = input.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));

        System.out.println(collect);
        //FInd max
        System.out.println("----------");

        Map.Entry<Character, Long> max = collect.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .orElseThrow();

        System.out.println(max);

    }
}
