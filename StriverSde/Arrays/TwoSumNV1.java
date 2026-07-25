package Arrays;
/*Two Sum : Check if a pair with given sum exists in Array
TC - O(n)
SC - O(1)
Naive Variant - 1
 */
public class TwoSumNV1 {
    public static String  twoSum(int arr[] , int target, int n){
        for(int i = 0; i < n; i++){
            for(int j = i+1; j < n; j++){
                if(arr[i] + arr[j] == target){
                    return "Yes";
                }
            }
        }
        return "NO";
    }

    public static void main(String[] args) {
        int arr[] = { 2,6, 5 , 8 , 11};
        int n = arr.length;
        int target = 14;
        String ans = twoSum(arr, target, n);
        System.out.println(ans);
    }
}
