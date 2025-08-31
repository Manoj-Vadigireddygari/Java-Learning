package StringCodingProblems;

import java.util.HashMap;
import java.util.Map;

public class StringNoOfWords {


    public int CountWords(String str){

        Map<String, Integer> wordCount = new HashMap<>();

        String[] words = str.split("\\s+");

        for(String word : words){

            wordCount.put(word,wordCount.getOrDefault(word,0)+1);
        }

        return wordCount.size();

    }

 public static void main(String[] args) {

        StringNoOfWords snow = new StringNoOfWords();

     String str = "My Name is Manoj and I am learning Java";

    System.out.println(snow.CountWords(str));



 }
}
