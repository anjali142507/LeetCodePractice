package Arrays;

public class BuyAndSell {
    //O(n)
    public static int StockBuyAndSell(int arr[], int n) {
        int maindiff = 0;
        int min = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] < min) {
                min = arr[i];
            } else {
                int diff = arr[i] - min;
                if (diff > maindiff) {
                    maindiff = diff;
                }
            }
        }
        return maindiff;
    }

    public static void main(String[] args) {
        int arr[] = {10, 7, 5, 8, 11, 9};
        //arr = 5, 4, 3, 2, 1
        int n = arr.length;
        System.out.println(StockBuyAndSell(arr, n));
    }
}
