package StreamsCoding;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ReverseString {

    public static void main(String[] args){

        String str = "Java Learning";

        String output = IntStream.range(0,str.length())
                .mapToObj(i->str.charAt((str.length()-1)-i))
                .map(String::valueOf)
                .collect(Collectors.joining());
        System.out.println(output);
    }
}
