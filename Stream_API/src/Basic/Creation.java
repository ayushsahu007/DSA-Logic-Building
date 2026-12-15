package Basic;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Creation {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice","Bob");
        //1.List   ---->    Stream
        Stream<String> st =  names.stream();

        //Array ---> Stream
        String[] arr = {"Java","Python","C","Ruby"};
       Stream<String> stream = Arrays.stream(arr);

       //Stream of
        Stream<Integer> integerStream = Stream.of(1,2,3);

        //Stream Generate
        Stream<Double> limit = Stream.generate(Math::random);





    }

}
