package Arrays;
//Find the repeating and missing numbers
//Naive TC- O(N*N)
//SC - O(1)
public class RepeatingAndMissingN {
    public static int[] findRepeatAndMissing(int arr[]){
        int n = arr.length;
        int repeating = -1 , missing = -1;
        for(int i = 1 ; i <=n; i++){
            int count = 0;
            for(int j = 0; j < n; j++){
                if(arr[j] == i){
                    count ++;
                }
            }
            if(count == 2){
                repeating = i;
            }else if(count == 0){
                missing = i;
            }
            if(repeating != -1 && missing != -1){
                break;
            }
        }
        int ans[] = {repeating, missing};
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
