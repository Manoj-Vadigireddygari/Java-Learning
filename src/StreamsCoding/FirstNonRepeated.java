package StreamsCoding;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

//7. Given a String, find the first non-repeated character in it using Stream functions?
public class FirstNonRepeated {

    public static void main(String[] args) {

       String str = "Abcdaefgb";


       Character output = str.chars().mapToObj(s ->Character.toLowerCase(Character.valueOf((char) s))).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new, Collectors.counting())).entrySet().stream().filter(entry -> entry.getValue() == 1).map(entry -> entry.getKey()).findFirst().get();

       System.out.println(output);


    }
}
