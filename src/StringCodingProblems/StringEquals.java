package StringCodingProblems;

public class StringEquals {

    public static void main(String[] args) {
        String str1 = "abc";
        String str2 = new String("abc");

        System.out.println(str1 == str2);

        System.out.println(str1.equals(str2));

        int a = 1;
        int b = 1;
        System.out.println(a == b);
    }
}
