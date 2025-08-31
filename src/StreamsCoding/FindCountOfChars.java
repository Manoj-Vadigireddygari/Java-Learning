package StreamsCoding;


import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

//22. Write a program to print the count of each character in a String?
public class FindCountOfChars {
    public static void main(String[] args) {

        String str = "abcdefgavecd";

        Map<Character,Long> output = str.chars().mapToObj(c->Character.toLowerCase(Character.valueOf((char) c))).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

        System.out.println(output);
    }
}
