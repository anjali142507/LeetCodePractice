package Strings;

import java.util.Arrays;

//sorting - O(nlogn) , SC - O(n)
public class ValidAnagramN {
    public static boolean isAnagram(String s1 , String s2){
        if(s1.length() != s2.length()){
            return false;
        }
        char arr[] = s1.toCharArray();
        char arr2[] = s2.toCharArray();

        Arrays.sort(arr);
        Arrays.sort(arr2);
        return Arrays.equals(arr, arr2);
    }

    public static void main(String[] args) {
        String s = "listen";
        String s2 = "silent";
        System.out.println(isAnagram(s, s2));
    }
}
