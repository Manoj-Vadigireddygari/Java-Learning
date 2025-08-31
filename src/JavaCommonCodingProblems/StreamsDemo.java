package JavaCommonCodingProblems;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;

public class StreamsDemo {

    public static boolean Prime(int n){

       if(n <= 1 ) return false;
       return IntStream.rangeClosed(2, (int) Math.sqrt(n)).allMatch(i -> n % i  != 0);
    }

    public static int factorial(int n){

        return IntStream.rangeClosed(1,n).reduce(1, (a,b)-> a*b);
    }

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        Optional<Integer> sum = list.stream().filter(StreamsDemo :: Prime).map(StreamsDemo :: factorial).reduce(Integer:: sum);
       System.out.println(sum.get());

    }
}
