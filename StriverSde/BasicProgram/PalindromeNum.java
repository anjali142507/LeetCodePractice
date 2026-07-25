package BasicProgram;

public class PalindromeNum {
    public static void main(String[] args) {
        int num = 1221;
        int temp = num;
        int rev = 0 , rem;
        while(temp != 0){
            rem = temp % 10;
            rev = ( rev * 10 )+ rem;
            temp = temp /10;
        }
        if(num == rev){
            System.out.println("Num is palindrome");
        }else{
            System.out.println("Not a palindrome");
        }
    }
}
