package StreamsCoding;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//10. Given a list of integers, sort all the values present in it in descending order using Stream functions?
public class SortDescending {

    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>(Arrays.asList(2,4,1,5,8,9,10,14,12,11,10));

        List<Integer> output = list.stream().distinct().sorted((v1,v2)->v2-v1).collect(Collectors.toList());

            System.out.println(output);
    }
}
