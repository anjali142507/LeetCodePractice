package Arrays;

public class MergeSortedarrOp2 {
    public static void swapIfGreater(long arr1[], long arr2[], int idx1, int idx2) {
        if (arr1[idx1] > arr2[idx2]) {
            long temp = arr1[idx1];
            arr1[idx1] = arr2[idx2];
            arr2[idx2] = temp;
        }
    }

    public static void merge(long arr1[], long arr2[], int n, int m) {
        int len = n + m;
        int gap = (len / 2) + (len % 2);

        while (gap > 0) {
            int left = 0;
            int right = left + gap;
            while (right < len) {
                // case 1: left in arr1[] and right in arr2[]:
                if (left < n && right >= n) {
                    swapIfGreater(arr1, arr2, left, right - n);
                }
                // case 2: left in arr2[] and right in arr2[]:
                else if (left >= n) {
                    swapIfGreater(arr2, arr2, left - n, right - n);
                }
                // case 3: left in arr1[] and right in arr1[]:
                else {
                    //left< n && right <n
                    swapIfGreater(arr1, arr1, left, right);
                }
                left++;
                right++;
            }
            // break if iteration gap=1 is completed:
            if (gap == 1) {
                break;
            }
            // Otherwise, calculate new gap:
            else {
                gap = (gap / 2) + (gap % 2);
            }
        }
    }
    public static void main(String[] args) {
        long[] arr1 = {1, 4, 8, 10};
        long[] arr2 = {2, 3, 9};
        int n = 4, m = 3;
        merge(arr1, arr2, n , m);
        for(long ele: arr1){
            System.out.print(ele + " ");
        }
        System.out.println();
        for(long ele2 : arr2){
            System.out.print(ele2 + " ");
        }
        System.out.println();
    }
}

