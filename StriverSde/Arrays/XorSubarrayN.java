package Arrays;

public class XorSubarrayN {
    public static int subarraysWithXorK(int arr[] , int k){
        int n = arr.length;
        int cnt = 0;

        //Step 1: Generating subarrays:
        for(int i = 0; i < n; i++){
            for(int j = i; j < n ; j++){
                //Step 2: Calculate Xor of all elements:
                int xorr = 0;
                for(int K = i; K <= j; K++){
                    xorr = xorr ^ arr[K];
                }
                //Step 3: check XOR and count:
                if(xorr == k) {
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
