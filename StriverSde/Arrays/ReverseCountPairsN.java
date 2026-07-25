package Arrays;

public class ReverseCountPairsN {
    public static int ReversePairs(int arr[]){
        int n = arr.length;
        int count = 0;
        for(int i = 0; i < n; i++){
            for(int j = i+1; j < n; j++){
                if(arr[i] > 2 * arr[j]){
                     count++;
                }
            }
        }
        return count;
    }
    public static void main(String args[]){
        int arr[] =  {4, 1, 2, 3, 1};
        System.out.println(ReversePairs(arr));
    }
}
