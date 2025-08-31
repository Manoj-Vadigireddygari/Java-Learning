package StreamsCoding;


import java.util.ArrayList;
import java.util.Arrays;

//4. Given the list of integers, find the first element of the list using Stream functions?
public class FindFirstElement {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9,10,2,3,5,7));

        Integer  output = list.stream().findFirst().get(); //  Returns an Optional Integer so that's why get method is used to extract the value.

        System.out.println(output);
    }

}
