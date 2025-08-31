package StreamsCoding;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FactorialOfANumber {

    public static int getFactorial(int number) {

        return IntStream.rangeClosed(1, number).reduce(1, (x, y) -> x * y);
    }

    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>(Arrays.asList(1,2,3,4,5));

        List<Integer> factorialList = list.stream().map(FactorialOfANumber::getFactorial).collect(Collectors.toList());
        System.out.println(factorialList);
    }
}
