package StreamsCoding;

//3. How to find duplicate elements in a given integers list in java using Stream functions?

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class DuplicateElements {

    public static void main(String[] args) {

        List<Integer> list1 = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9,10,2,3,5,7));

        HashSet<Integer> set = new HashSet<>();

        List<Integer> duplicateElements = list1.stream().filter(n-> ! set.add(n)).collect(Collectors.toList());

        System.out.println(duplicateElements);
    }
}
