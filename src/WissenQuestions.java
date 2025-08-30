import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class WissenQuestions {

    public static void main(String[] args) {

        String str ="GEETA";

        char[] arr = str.toCharArray();

        Map<Character, Long> map = str.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

        System.out.println(map);
    }



}
