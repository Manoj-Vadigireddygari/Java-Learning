package Java8Features;

import java.util.Scanner;

public class Java8DataAndTimeAPI
{
    public static void main(String[] args)
    {

        System.out.println("Current Local Date :"+java.time.LocalDate.now());

        System.out.println("Current Time :"+java.time.LocalTime.now());

        System.out.println("Current Date and Time :"+java.time.LocalDateTime.now());

    }
}
