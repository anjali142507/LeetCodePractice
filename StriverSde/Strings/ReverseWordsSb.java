package Strings;

public class ReverseWordsSb {
    public static String reverse(String s){
        int left = 0;
        int right = s.length()-1;

        String temp = "";
        StringBuilder ans = new StringBuilder();

        //Iterate the string and keep on adding to form a word
        //If empty space is encountered then add the current word to the result
        while(left <= right){
            char ch = s.charAt(left);
            if(ch !=  ' '){
                temp+=ch;
            }else{ //ch == ' '
                if(!temp.equals("")){
                    ans.insert(0 , temp + " ");
                    temp = "";
                }
            }
            left++;
        }
        //If not empty string then add to the result(Last word is added)

        if(!temp.equals("")){
            ans.insert(0 , temp + " ");
        }
        // Remove trailing space
        return ans.toString().trim();
    }

    public static void main(String[] args) {
        String s = "Anjali becomes an Software          engineer";
        System.out.println(reverse(s));
    }
}
