package StreamsCoding;

//16. How to use map to convert object into Uppercase in Java 8?
public class StringToUpperCase {

    public static void main(String[] args) {

        String str = "Manoj,Java Learning";

        str.chars().mapToObj(s->Character.toUpperCase(Character.valueOf((char) s))).forEach(st->System.out.print(st));
    }
}
