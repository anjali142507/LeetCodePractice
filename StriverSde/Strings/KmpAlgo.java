package Strings;

public class KmpAlgo {
    public static int[] buildLps(String needle){ //pattern
        int m = needle.length();
        int lps[] = new int[m];
        int len = 0;// length of previous longest prefix suffix:
        int i = 1;
        while(i < needle.length()){
            if(needle.charAt(i) == needle.charAt(len)){
                len++;
                lps[i] = len;
                i++;
            }else{
                if(len > 0){
                    len = lps[len -1];  // fallback
                }
                else{
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }
    public static int strStr(String haystack , String needle){
        int n = haystack.length();
        int m = needle.length();
        int lps[] = buildLps(needle);
        int i = 0, // pointer for haystack:
             j = 0;// pointer for needle:
        while(i < n){
            if(haystack.charAt(i) == needle.charAt(j)){
                i++;
                j++;
                if(j == m){
                    return i - j;  // match found:
                }
            }
            else{
                if(j > 0){
                    j = lps[j - 1]; // fallback in pattern:
                }else{
                    i++;
                }
            }
        }
        return -1; // no match found:
    }

    public static void main(String[] args) {
        String haystack = "abxabcabcaby";
        String needle = "abcaby";
        System.out.println(strStr(haystack, needle));
    }
}
