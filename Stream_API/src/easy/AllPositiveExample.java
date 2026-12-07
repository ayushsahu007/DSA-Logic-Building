package easy;

import java.util.Arrays;
import java.util.List;

public class AllPositiveExample {
    public static void main(String[] args) {
        List<Integer> num = Arrays.asList(5,10,3,8,2);

        boolean match =  num.stream()
                .allMatch(n -> n>0);

        System.out.println(match);
    }
}
