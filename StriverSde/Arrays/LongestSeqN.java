package Arrays;

public class LongestSeqN {
    public static boolean linearSearch(int arr[], int num){
        int n = arr.length;
        for(int i = 0; i < n; i++){
            if(arr[i] == num){
                return true;
            }
        }
        return false;
    }
    public static int longestSeq(int arr[] , int n){
           int longest = 1;
        //pick a element and search for its consecutive numbers:
           for(int i = 0; i < n; i++){
               int x = arr[i];
               int count = 1;
               //search for consecutive numbers using linear search:
               while(linearSearch(arr, x + 1) == true){
                   x += 1;
                   count +=1;
               }
               longest = Math.max(longest , count);
           }
           return longest;
    }

    public static void main(String[] args) {
        int[] a = {100, 200, 1, 3, 2, 4};
        int n = a.length;
        System.out.println(longestSeq(a, n));
    }
}
