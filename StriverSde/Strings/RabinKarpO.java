package Strings;

public class RabinKarpO {
    public static int searchRepeatedString(String text , String pattern){
        int N = text.length(); //length of text
        int M = pattern.length(); //length of pattern
        int p = 5381;  // Large Prime Number for modulo operations to reduce collisions
        int d = 256 ; // Number of characters in the input alphabet (ASCII) or  Base Value

        int patternHash = 0; // Hash Value for Pattern
        int windowHash = 0; //Hash Value for current window of text
        int h = 1; // the value of d ^ (M-1) used for rolling hash

        boolean match = false;

        //preCompute h = (d ^(M-1))% p

        for(int i = 0; i < M-1 ; i++){
            h = (h * d) % p;
        }
        // Calculate initial hash values for pattern and first window of text
        for(int i = 0; i < M; i++){
            patternHash = (d *patternHash + pattern.charAt(i)) % p;
            windowHash = (d * windowHash + text.charAt(i)) % p;
        }

        int matchCount = 0 ; //  To count total matches found

        // Slide the pattern over text one character at a time
        for(int i = 0; i <= N- M; i++) {
            if(patternHash == windowHash) {
                match = true;
                // If hash values of current window and pattern match, then check characters one by one
                for (int j = 0; j < M; j++) {
                    if (pattern.charAt(j) != text.charAt(i + j)) {
                        match = false;
                        break;
                    }
                }
                if (match) {
                    System.out.println(i);
                    matchCount++;
                }
            }
            // Calculate hash value for next window by removing leading char and adding trailing char
            if (i < N - M) {
                   windowHash = (d * (windowHash- text.charAt(i) * h) + text.charAt(i + M)) % p;

                    // Make sure hash value is positive
                if(windowHash < 0){
                    windowHash += p;
                }
            }
        }

        // If no matches were found, print message
        if (matchCount == 0) {
            System.out.println("No matches found.");
        }

        return matchCount; // Return total number of matches found
}

    public static void main(String[] args) {
        String text =  "ababcabcababc";
        String pattern="abc";
        searchRepeatedString(text, pattern);
    }
}
