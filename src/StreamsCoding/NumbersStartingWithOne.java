package StreamsCoding;


//2. Given a list of integers, find out all the
//  numbers starting with 1 using Stream functions?


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class NumbersStartingWithOne {
    public static void main(String[] args) {

      List<Integer> list = new ArrayList<>(Arrays.asList(123,234,13,14,45,36,37,128,29,10));

        List<String> output = list.stream().map(n->n+"").filter(n-> n.startsWith("1")).collect(Collectors.toList());

        System.out.println(output);

        ArrayList<Integer> list2 = new ArrayList<>(Arrays.asList(123,234,13,14,45,36,37,128,29,10));


        List<String> output1 = list2.stream().map(Object::toString).filter(n->n.startsWith("1")).collect(Collectors.toList());

        System.out.println(output1);

    }
}
