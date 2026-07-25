package Strings;

public class ReverseWordO {
    public static String reverseWords(String s){
        s = s.trim();
        int n = s.length();
        String res = "";
        for(int i = n-1; i>= 0;){

            while(i>=0 && s.charAt(i) == ' '){
                i--;
            }
            if(i < 0){
                break;
            }
            int j = i;

            while(i>=0 && s.charAt(i) != ' '){
                i--;
            }
            if(!res.equals("")){
                res+=" ";
            }
            res+=s.substring(i+1, j+1);
        }
        return res;
    }

    public static void main(String[] args) {
        String str = "       Anjali            engineer          software";
        System.out.println(reverseWords(str));
    }
}
