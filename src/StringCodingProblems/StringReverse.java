package StringCodingProblems;

public class StringReverse {

    public String stringReverse(String s){

        int left =0;
        int right = s.length() -1;
        char[] chars = s.toCharArray();
        while(left < right){
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;

            left++;
            right--;
        }

        return new String(chars);
    }


    public static void main(String[] args){

         String str = "Manoj";

         StringReverse sr = new StringReverse();

         System.out.println(sr.stringReverse(str));


    }
}
