package StreamsCoding;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//14. Java 8 program to perform cube on list elements and filter numbers greater than 50.
public class CubeofElementsGreaterthanFifty {
    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7));

        List<Integer> output = list.stream().map(n -> n*n*n).filter(n -> n>50).collect(Collectors.toList());

        System.out.println(output);
    }
}
