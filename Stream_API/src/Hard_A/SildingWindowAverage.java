package Hard_A;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
//Given a List of Integers , compute the average of every 3 element sliding window
public class SildingWindowAverage {
    public static void main(String[] args) {

        List<Integer> input = Arrays.asList(4, 8, 15, 16, 23, 42);

        int window = 3;
        List<Double> l = IntStream.range(0, input.size() - 2)
                .mapToObj(i -> (input.get(i) + input.get(i + 1) + input.get(i + 2)) /3.0)
                .toList();

        System.out.println(l);
        // Calculate sliding window averages
        List<Double> list = IntStream.range(0, input.size() - window + 1)
                .mapToObj(i -> input.subList(i, i + window)
                        .stream()
                        .mapToInt(Integer::intValue)
                        .average()
                        .orElse(0.0))
                .toList();

        System.out.println("Sliding Window Average: " + list);



        // Create sliding windows
        List<List<Integer>> list1 =
                IntStream.range(0, input.size() - window + 1)
                        .mapToObj(i -> input.subList(i, i + window))
                        .toList();

        System.out.println("Sliding Windows: " + list1);
    }
}