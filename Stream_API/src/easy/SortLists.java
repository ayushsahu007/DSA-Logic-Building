package easy;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortLists {
    public static void main(String[] args) {
        List<Integer> num = Arrays.asList(1,5,50,42,8,23);
       List<Integer> sort =  num.stream()
                .sorted()
                .toList();

        System.out.println(sort);
        //Revesrse Order
        List<Integer>reverseSort = num.stream()
                .sorted(Comparator.reverseOrder())
                .toList();

        System.out.println(reverseSort);
    }
}
