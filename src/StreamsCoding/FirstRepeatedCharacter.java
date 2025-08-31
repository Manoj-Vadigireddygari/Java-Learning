package StreamsCoding;

import java.util.LinkedHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

//8. Given a String, find the first repeated character in it using Stream functions?
public class FirstRepeatedCharacter {
    public static void main(String[] args) {

        String str = "Learning Java";

        Character output = str.chars().mapToObj(s -> Character.toLowerCase(Character.valueOf((char) s)))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting()))
                .entrySet().stream().filter(entry -> entry.getValue() > 1).map(entry -> entry.getKey()).findFirst().get();

        System.out.println(output);
    }
}
