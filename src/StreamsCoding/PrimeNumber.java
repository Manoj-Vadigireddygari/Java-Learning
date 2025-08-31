package StreamsCoding;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

//Q. Check if a list of integers contains a prime number using Java streams:
public class PrimeNumber {

    public static boolean isPrime(int n){

        if(n <= 1) return false;
        for(int i=2; i<=Math.sqrt(n);i++){

            if(n%i==0){
                return false;
            }
        }

        return true;

    }
public static boolean isPrime2(int n){

        if(n<=1) return false;
        return IntStream.rangeClosed(2, (int)Math.sqrt(n)).allMatch(i-> n%i != 0);
}
    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9,10));

        List<Integer> primenumbers = list.stream().filter(PrimeNumber::isPrime).collect(Collectors.toList());

        System.out.println(primenumbers);

        List<Integer> primenumbers2 = list.stream().filter(PrimeNumber::isPrime2).collect(Collectors.toList());

        System.out.println(primenumbers2);
    }
}
