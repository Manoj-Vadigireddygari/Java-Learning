package StreamsCoding;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

// 1. Given a list of integers, find out all the even numbers that exist
//    in the list using Stream functions?
public class EvenNumbers {

  public static void main(String[] args) {

      List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

      List<Integer> output = list.stream().filter(n->n%2 == 0).collect(Collectors.toList());


      System.out.println(output);

  }



}
