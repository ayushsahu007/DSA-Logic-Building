package superEasy;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class MaxNumber {
    public static void main(String[] args) {
        List<Integer> num = Arrays.asList(5,10,2,8,20);

//        Integer max = num.stream()
//                .reduce(0,(a,b) -> Integer.max(a,b));

        Optional<Integer> max = num.stream()
                        .reduce(Integer::max);


        //for optional
        System.out.println(max.get());

    }
}
