package superEasy;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class EvenSquareSum {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

//       Integer sum =  nums.stream()
//                .filter( n -> n%2==0)
//                .map(n -> n * n)
//                .reduce(0,(a,b) -> a+b);
//        System.out.println(sum);

        Optional<Integer> sum  =  nums.stream()
                .filter( n -> n%2==0)
                .map(n -> n * n)
                .reduce(Integer::sum);
        System.out.println(sum.get());


    }
}
