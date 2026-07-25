package Strings;
public class ReverseWordInPlace{

    public static String Reverse(String[] words) {
        int left = 0, right = words.length - 1;
        while (left < right) {
            String temp = words[left];
            words[left] = words[right];
            words[right] = temp;
            left ++;
            right --;
        }
        String res = String.join(" ", words);
        return res;
    }
    public static String reverseword(String str){
        String[] words = str.trim().split("\\s+");
        str = Reverse(words);
        return str;
    }

    public static void main(String[] args) {
        String s = "          Anjali               Engineer              Software               ";
        System.out.println(reverseword(s));
    }
}
