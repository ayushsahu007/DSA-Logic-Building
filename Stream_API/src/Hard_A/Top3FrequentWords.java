package Hard_A;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//Find Top 3 Most Frequent Words in a Paragraph
public class Top3FrequentWords {
    public static void main(String[] args) {
        String paragraph = "Java is great . Java is Object oriented . Java Stream are powerful , and java is fun!";

        //step 1 Convert to each word
        Map<String, Long> collect = Arrays.stream(
                paragraph.toLowerCase()
                        .replaceAll("^a-z\\s", "")
                        .split(" ")
                //
        ).collect(Collectors.groupingBy(
                Function.identity(),
                Collectors.counting()
        ));
        //  stream.forEach(System.out::println);
        System.out.println(collect);

        List<Map.Entry<String, Long>> list = collect.entrySet()
                .stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(3)
                .toList();

        System.out.println(list);

        List<Long> topFrequency = list.stream()
                .map(Map.Entry::getValue)
                .distinct()
                .limit(3)
                .toList();
        System.out.println(topFrequency);



    }
}
