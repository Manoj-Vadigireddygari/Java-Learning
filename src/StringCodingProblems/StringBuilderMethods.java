package StringCodingProblems;

public class StringBuilderMethods {

    public static void main(String[] args) {

        String str = "Hello, Java";

        StringBuffer sbf = new StringBuffer();

        StringBuilder sb = new StringBuilder();

        sb.append(str);  // To Append Any string.
        System.out.println("Sting Append : "+sb);

        sb.reverse();

        System.out.println("String Reverse = "+sb);

        sb.reverse();

        sb.insert(7,"Learning ");
        System.out.println("String Insert : "+sb);


    }
}
