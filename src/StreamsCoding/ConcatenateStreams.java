package StreamsCoding;


import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

//13. Write a Java 8 program to concatenate two Streams?
public class ConcatenateStreams {

    public static void main(String[] args) {

        List<String> strings = Arrays.asList("a", "b", "c", "d", "e", "f");
        List<String> strings2 = Arrays.asList("g", "h", "i", "j", "k", "l");

         Stream.concat(strings.stream(), strings2.stream()).forEach(str -> System.out.print(str+","));
    }
}
