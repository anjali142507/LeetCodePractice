package Strings;
//Sorting Better Approach
import java.util.Arrays;

public class LongestCommonPrefixB {
    public static String longestCommonPrefix(String strs[]){
       if(strs.length == 0 || strs == null){
           return "";
       }
       Arrays.sort(strs);
       String first = strs[0];
       String last = strs[strs.length - 1];
       int i = 0;
       while(i < first.length() && first.charAt(i) == last.charAt(i)){
           i++;
       }
       return first.substring(0 , i);
    }
    public static void main(String[] args) {
        String str[] = {"flower", "fly","flow", "flight"};
        System.out.println(longestCommonPrefix(str));
    }
}
