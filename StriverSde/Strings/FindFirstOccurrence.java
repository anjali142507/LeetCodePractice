package Strings;

public class FindFirstOccurrence {
    //Same like rabin carp
        public static int repeatedString(String text , String pattern){
            int n = text.length();
            int m = pattern.length();

            for(int i = 0; i <= n - m; i++){
                int j;
                for(j = 0; j < m; j++){
                    if(text.charAt(i + j) != pattern.charAt(j)){
                        break;
                    }
                }
                if(j == m){
                    return i; // First match found
                }
            }

            return -1; // No match found
        }

        public static void main(String[] args) {
            String text =  "leetcode";
            String pattern = "leeto";
            int index = repeatedString(text, pattern);
            System.out.println("First occurrence at index: " + index);
        }
    }

