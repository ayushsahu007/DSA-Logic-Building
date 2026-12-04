package superEasy;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FilterEvenNumbers {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        //1.Convert to Stream
       Stream<Integer> steram = nums.stream();
       //2. apply filter
       List<Integer> result =  steram.filter(n -> n%2==0)
                .collect(Collectors.toList());
        System.out.println(result);
    }
}
