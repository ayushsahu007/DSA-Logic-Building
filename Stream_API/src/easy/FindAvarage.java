package easy;

import java.util.Arrays;
import java.util.List;

public class FindAvarage {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(5,10,15,20,25);

       double avg =  nums.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);

        System.out.println(avg);



    }
}
