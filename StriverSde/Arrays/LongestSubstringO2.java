package Arrays;

import java.util.HashMap;

public class LongestSubstringO2 {
    public static int longestLen(String str){
        HashMap<Character, Integer> map = new HashMap<>();
        int left = 0 , right = 0 , len = 0;
        int n = str.length();
        while(right < n){
            if(map.containsKey(str.charAt(right))){
                  left = Math.max(map.get(str.charAt(right)) + 1 , left);
            }
            map.put(str.charAt(right), right);
            len = Math.max(right - left + 1, len);
            right++;
        }
        return len;
    }

    public static void main(String[] args) {
        String str = "abcaabcdba";
        System.out.println(longestLen(str));
    }
}
