package Strings;

public class RabinCarp {
    public static void repeatedString(String text, String pattern){
        int n = text.length();
        int m = pattern.length();

        int j ;
        for(int i = 0; i <= n- m; i++){
            for(j = 0 ; j < m; j++){
                if(pattern.charAt(j) != text.charAt(i + j)){
                    break;
                }
            }
                if(j == m){
                    System.out.println(i);
                }
        }
    }

    public static void main(String[] args) {
        String text =  "ababcabcababc";
        String pattern="abc";
        repeatedString(text, pattern);
    }
}
