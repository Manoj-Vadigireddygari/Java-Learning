package StreamsCoding;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

//6. Given a list of integers, find the maximum value element present in it using Stream functions?
public class FindMaxElement {

    public static void main(String[] args) {

        ArrayList<Integer> list1 = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9,10));

        Integer output = list1.stream().max((v1,v2)->v1-v2).get();
        System.out.println(output);
    }
}
