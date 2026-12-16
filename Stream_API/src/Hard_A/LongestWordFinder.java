package Hard_A;

import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Stream;

//Find the Longest Word in a Sentence Ignoring Case and Punctuation
public class LongestWordFinder {
    public static void main(String[] args) {

        String sentence = "The quick , brown fox jumped over the lazy dog!";


        Stream<String> stream = Arrays.stream(
                sentence.toLowerCase()
                        .split(" ")

        );

        stream.forEach(System.out::println);

        System.out.println("-----------------------");
        Stream<String> stream1 = Arrays.stream(
                sentence.toLowerCase()
                        .replaceAll("[^a-z\\s]","")
                        .split(" ")

        );

        stream1.forEach(System.out::println);
        System.out.println("------------------------------");
        String stream2 = Arrays.stream(
                        sentence.toLowerCase()
                                .replaceAll("[^a-z\\s]", "")
                                .split(" ")
                )
                .max(Comparator.comparing(String::length))
                .orElse("");

        System.out.println(stream2);




    }
}
