package Strings;

import java.util.HashMap;

public class ValidAnagramB2 {
    public static boolean isAnagram(String s , String t){
        if(s.length() != t.length()){
            return false;
        }
        HashMap<Character , Integer> map = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();

        for(char ch : s.toCharArray()){
            map.put(ch , map.getOrDefault(ch , 0) + 1);
        }
        for(char ch : t.toCharArray()){
            map2.put(ch , map2.getOrDefault(ch , 0) + 1);
        }
        return map.equals(map2);
    }
    public static void main(String[] args) {
        String s1 = "silent";
        String s2 = "lisent";
        System.out.println(isAnagram(s1, s2));
    }
}
