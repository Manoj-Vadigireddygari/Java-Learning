package StreamsCoding;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

//Q. Find the longest string in a list of strings using Java streams:
public class LongestString {

    public static void main(String[] args) {

        List<String> list = new ArrayList<>(Arrays.asList("Manoj","Murali","Sekhar","Soma"));

        String str = list.stream().max(Comparator.comparingInt(String::length)).get();

        System.out.println(str);
    }


}
