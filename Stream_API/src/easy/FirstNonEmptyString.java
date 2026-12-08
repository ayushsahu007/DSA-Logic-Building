package easy;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FirstNonEmptyString {
    public static void main(String[] args) {
        List<String> str = Arrays.asList("","","Hello","World","");
//       List<String> list =  str.stream()
//                .filter(s -> !s.isEmpty())
//                .toList();
//        System.out.println(list);

        Optional<String> list =  str.stream()
                .filter(s -> !s.isEmpty())
                .findFirst();
        System.out.println(list.get());

    }
}
