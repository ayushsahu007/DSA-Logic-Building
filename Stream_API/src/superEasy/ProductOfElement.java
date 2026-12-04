package superEasy;

import java.util.Arrays;
import java.util.List;

public class ProductOfElement {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,2,3,4,5);

       Integer product =  nums.stream()
                .reduce(1,(a,b) -> a * b);
        System.out.println(product);

    }
}
