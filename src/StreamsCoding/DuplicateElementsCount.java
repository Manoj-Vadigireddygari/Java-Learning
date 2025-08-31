package StreamsCoding;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

//19. How to find only duplicate elements with its count from the String ArrayList in Java8?
public class DuplicateElementsCount {

    public static void main(String[] args) {

        List<String> list = new ArrayList<>(Arrays.asList("Manoj", "Java", "Learning", "Manoj", "Java"));

        Map<String, Long> map = list.stream().collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().filter(entry -> entry.getValue() > 1).collect(Collectors.toMap(e->e.getKey(),e->e.getValue()));

        System.out.println(map);
    }
}
