package superEasy;

import java.util.Arrays;
import java.util.List;

public class SumOfEvenNumber {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

     Integer evenSum =    nums.stream()
                .filter(n->n%2==0)
                .reduce(0,(a,b) -> a+b);
        System.out.println(evenSum);
    }
}
