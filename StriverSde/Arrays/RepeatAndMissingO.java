package Arrays;
/* TC-O(N)
SC- O(1)
 */
public class RepeatAndMissingO {
    public static int[] findRepeatAndMissing(int arr[]){
        long n = arr.length;
        long Sn =( n *(n+1)) /2;
        long S2n = (n*(n+1) * (2*n+1)) / 6;

        //Calculate S & S2
        long s = 0 , s2 = 0;
        for(int i = 0; i < n; i++){
            s+=arr[i];
            s2+=(long)arr[i] * (long)arr[i];
        }
        //S- SN = X-Y
        long val1 = s- Sn;
        //X-Y = val1

        //S2 - S2N = X^2 - Y^2
        long val2 = s2 - S2n;
        /*X^2 - Y^2 = val2
        (X+Y) (X-Y) = val2
        X+Y = val2/X-Y ....X-Y = val1
         */
        val2 =val2 / val1;

        //Find x & y : X-Y = val1 ---(1), X+Y = val2----(2)
        long x = (val1 + val2) / 2;
        //  get value of y with equation 2
        long y = val2 - x;

        int ans[] = {(int)x , (int)y};
        return ans;
    }

    public static void main(String[] args) {
        int arr[] = {3, 1, 2, 5, 4, 6, 7 ,5};
        int ans [] = findRepeatAndMissing(arr);
        for(int i: ans){
            System.out.print(i + " ");
        }
        System.out.println();
    }
}