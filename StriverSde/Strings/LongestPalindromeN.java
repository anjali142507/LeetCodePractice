package Strings;

public class LongestPalindromeN {
    // Check if given substring is a palindrome:
    public static boolean isPalindrome(String s , int start , int end){
        while(start < end){
            if(s.charAt(start++) != s.charAt(end--) ){
                return false;
            }
        }
        return true;
    }
    public static String longestPalindrome(String s){
        int n = s.length();
        int maxLen = 1, startIdx = 0;
        for(int i = 0; i < n; i++){
            for(int j = i; j < n; j++){
                if(isPalindrome(s, i , j) && (j - i + 1 > maxLen)){
                    startIdx = i;
                    maxLen = j - i + 1;
                }
            }
        }
        return s.substring(startIdx, startIdx + maxLen);
    }

    public static void main(String[] args) {
        String str = "ababb";
        System.out.println(longestPalindrome(str));
    }
}
