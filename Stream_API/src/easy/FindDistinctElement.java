package easy;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class FindDistinctElement {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,2,3,4,5,2,3,2,2,2,5,2,1,2,34,5,3);

        //way 1
        Set<Integer> set = nums.stream()
                .collect(Collectors.toSet());
        System.out.println(set);
        System.out.println("---------------------------------");
        //way 2
        HashSet<Integer> set1 = new HashSet<>(nums);
        System.out.println(set1);
        System.out.println("---------------------------------");
        //way 3
       List<Integer> n =  nums.stream()
                .distinct()
                .toList();
        System.out.println(n);

    }
}
