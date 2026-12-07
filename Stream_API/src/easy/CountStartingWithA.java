package easy;

import java.util.Arrays;
import java.util.List;

public class CountStartingWithA {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("Apple","Banana","Avacado","Grapes","Orange");
      List<String> count =   fruits.stream()
                .filter(fr -> fr.startsWith("A"))
                .toList();

        System.out.println(count);
    }
}
