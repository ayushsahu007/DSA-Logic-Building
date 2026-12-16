package Basic;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;


public class Ques1 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        //find Even Number
        list.stream().filter( x -> x%2 == 0).forEach(System.out::println);
        System.out.println("-----------------------------");
        //Square Each Number
        list.stream().map(x -> x*x).forEach(System.out::println);
        System.out.println("-----------------------------");
        //Find the Sum of All Numbers
        int sum = list.stream().reduce(0, (a,b) -> a+b);
        System.out.println("Sum of All Numbers: " + sum);
        System.out.println("---------------------------------------------");
        //Count numbers greater than 5
       long c =  list.stream().filter(x -> x >5).count();
       System.out.println("Count of All Numbers: " + c);
        System.out.println("-----------------------------------------------");

        //Find max and min element
        Optional<Integer> max = list.stream().max(Integer::compareTo);
        System.out.println("Max Element: " + max.get());

        Optional<Integer> min = list.stream().min(Integer::compareTo);
        System.out.println("Min Element: " + min.get());



    }
}
