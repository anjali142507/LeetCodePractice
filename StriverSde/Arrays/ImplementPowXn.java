package Arrays;
/* brute force
SC- O(N)
TC- O(1)
 */
public class ImplementPowXn {
    public static double myPow(double x, int n){
        double ans = 1.0;
        for(int i = 0; i < n; i++){
            ans = ans * x;
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(myPow(2, -1));
    }
}
