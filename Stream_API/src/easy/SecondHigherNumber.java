package easy;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class SecondHigherNumber {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,22,4,5,10,18,9);

     Optional<Integer> lists  = list.stream()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();

        System.out.println(lists.get());

    }
}
