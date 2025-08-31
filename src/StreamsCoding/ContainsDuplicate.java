package StreamsCoding;


import java.util.Arrays;
import java.util.HashSet;

//11. Given an integer array nums, return true if any value appears at least twice in the array, and return false if every element is distinct.
public class ContainsDuplicate {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5,1};

        HashSet<Integer> set = new HashSet<>();

        Boolean output = Arrays.stream(arr).anyMatch(n -> !set.add(n));

        System.out.println(output);
    }
}
