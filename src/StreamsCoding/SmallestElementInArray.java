package StreamsCoding;


import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;

//Q. Find the kth smallest element in an array using Java streams:
public class SmallestElementInArray {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};

        int k =3;
        Optional<Integer> smallestElement = Arrays.stream(arr).boxed().sorted((v1,v2)->v2-v1).skip(k-1).findFirst();
        System.out.println(smallestElement.get());

    }
}
