package Strings;
//Naive Substring Matchingg
public class RabinCarpN {
    public static int repeatedString(String text , String pattern){
        int n = text.length();
        int m = pattern.length();
        int count = 0;
        boolean match = false;

        int j ;
        for(int i = 0; i <= n-m; i++){
            for(j = 0; j < m; j++){
                if(pattern.charAt(j) != text.charAt(i+ j)){
                    break;
                }
            }
            if(j == m){ // match found
               if(match){
                   System.out.println(", ");
               }
                System.out.print(i);
               match = true;
               count++;
            }
        }
        if(count == 0){
            System.out.println("Match not found");
        }else{
            System.out.println();
        }
        return count;
    }
    public static void main(String[] args) {
        String text =  "ababcabcababc";
        String pattern="abc";
        repeatedString(text, pattern);
    }
}

