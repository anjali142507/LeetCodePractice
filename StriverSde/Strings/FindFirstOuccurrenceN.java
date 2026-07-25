package Strings;

public class FindFirstOuccurrenceN {
    public static int strStr(String haystack , String needle){
        int N = haystack.length();
        int M = needle.length();

        if(M == 0){ // Edge Case
            return 0;
        }
        for(int i = 0; i<= N- M; i++){
            if(haystack.substring(i , i + M).equals(needle)){
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        String haystack = "sadbutsad";
        String needle = "sad";
        System.out.println(strStr(haystack, needle));
    }
}
