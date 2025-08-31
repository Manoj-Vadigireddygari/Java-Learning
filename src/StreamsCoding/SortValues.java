package StreamsCoding;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//9. Given a list of integers, sort all the values present in it using Stream functions?
public class SortValues {

    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>(Arrays.asList(1,8,9,10,34,23,6,8,9,15,23,24,20,18));

        List<Integer> sortedList = list.stream().distinct().sorted().collect(Collectors.toList());

            System.out.println(sortedList);

            list.stream().distinct().forEach(System.out::println);
    }
}
