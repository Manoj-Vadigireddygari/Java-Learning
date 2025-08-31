package Collections.Comparator;

import java.util.Arrays;

public class CoomparatorExample {
    
    
    
    public static void main(String[] args) {
        Integer[] arr = {1,6,4,3,2,9,11,13,12};
        Arrays.sort(arr,(Integer v1,Integer v2)-> v2-v1);
     for(int v: arr){
         System.out.println(v);
     }
    }
}
