package Strings;

import java.util.Arrays;
import java.util.Collections;

public class ReverseWordsBuiltIn {
    public static String reverse(String s){
        // Trim the string and split by one or more spaces using regex
        String words[] = s.trim().split("\\s+");
        //Reverse the list of words
        Collections.reverse(Arrays.asList(words));
        //Join the reversed words with a single space
        return String.join(" ",words);
    }

    public static void main(String[] args) {
        String str = " Anjali          Engineeer Software ";
        System.out.println(reverse(str));
    }
}
