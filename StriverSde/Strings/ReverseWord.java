package Strings;

public class ReverseWord {
    public static String reverseString(String s){
           String res = "";
           for(int i = s.length()-1; i >=0; i--){
               res+=s.charAt(i);
           }
           return res;
    }
    public static String reverseword(String str){
        int n = str.length();
        String ans = "";
       //Reverse the entire string
        str = reverseString(str);
        for(int i = 0; i < n; i++){
            String word = "";
            // Extract the word:
        while(i < n && str.charAt(i) != ' '){
            word+=str.charAt(i);
            i++;
        }
        //Reverse the word
        word = reverseString(word);
        if(word.length() >0){
            ans+= " " + word;
        }
        }
        return ans.substring(1);
    }

    public static void main(String[] args) {
        String str = "             Software Engineer       Anjali";
        System.out.println(reverseword(str));
    }
}
