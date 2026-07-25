package Arrays;

public class XorSubarrayB {
    public static int subarraysWithXorK(int arr[], int k){
        int n = arr.length;
        int cnt = 0;

        for(int i = 0; i < n; i++){
            int xorr = 0;
            for(int j = i;j < n; j++){
                xorr = xorr ^ arr[j];
            if(xorr == k){
                cnt++;
            }
            }
        }
        return cnt;
    }
    public static void main(String[] args) {
        int arr[] = { 4, 2, 2, 6, 4};
        int k = 6;
        int ans = subarraysWithXorK(arr, k);
        System.out.println(ans);
    }
}
