package Strings;

public class CountAndSayRec {
    // Recursive function to generate the nth term of the Count and Say sequence:
    public static String countAndSay(int n ){
        //base case:
        if(n == 1){
            return "1";
        }
        // Recursive call: get the (n-1)th term:
        String prev = countAndSay(n-1);
        StringBuilder res = new StringBuilder();

        int count = 1;
        for(int i  = 1; i < prev.length() ; i++){
            if(prev.charAt(i) == prev.charAt(i - 1)){
                count++;
            }else{
                res.append(count).append(prev.charAt(i - 1));
                 //Reset count for new character group:
                count = 1;
            }
        }
        res.append(count).append(prev.charAt(prev.length() - 1));
        return res.toString();
    }

    public static void main(String[] args) {
        int n = 6;
        System.out.println(countAndSay(n));
    }
}

