package StreamsCoding;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

//18. How to count each element/word from the String ArrayList in Java8?
public class WordCount {

    public static void main(String[] args) {

        List<String> list = new ArrayList<>(Arrays.asList("Manoj","Murali","Manoj","Java"));

        Map<String, Long> map = list.stream().collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));

        System.out.println(map);
    }
}
