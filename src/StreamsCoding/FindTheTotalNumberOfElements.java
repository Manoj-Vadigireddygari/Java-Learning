package StreamsCoding;

import java.util.ArrayList;
import java.util.Arrays;

//5. Given a list of integers, find the total number of elements present in the list using Stream functions?
public class FindTheTotalNumberOfElements {

    public static void main(String[] args) {

        ArrayList<Integer> list1 = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9,10));

        long output = list1.stream().count();  // Count Function Returns Long type.

        System.out.println(output);
    }
}
