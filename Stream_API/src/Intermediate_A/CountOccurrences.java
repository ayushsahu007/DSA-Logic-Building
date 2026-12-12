package Intermediate_A;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

//Count Occurrences of each element in a List
public class CountOccurrences {
    public static void main(String[] args) {
        List<String> items = Arrays.asList("Apple","Cat","Banana","Dog","Apple","Cat","Banana");

       Map<String,Long> output =  items.stream()
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

        System.out.println(output);

    }
}
