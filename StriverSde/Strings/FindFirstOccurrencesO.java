package Strings;

public class FindFirstOccurrencesO {
    public static int findFirstOcuurence(String str , String s){
        int i = 0;
        for(int j = 0; j < str.length();j ++){
            if(str.charAt(j) == s.charAt(i)){
                i++;
            }else{
                j -= i;
                i = 0;
            }
            if(i == s.length()){
                return j - i +1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        String haystack = "sadbutsad";
        String needle = "sad";
        System.out.println(findFirstOcuurence(haystack, needle));
    }
}
