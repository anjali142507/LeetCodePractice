package Arrays;
//using frequency array
/* TC - O(N)
    SC - O(N)
 */
public class FindDuplicate2 {
    public static int findDuplicateEle(int arr[]){
        int n = arr.length;
        int freq[] = new int[n+1];
        for(int i = 0; i <n;i++){
            if(freq[arr[i]] == 0){
                freq[arr[i]] += 1;
            }else{
                return arr[i];
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        int arr[] = {1, 4, 3 , 2, 2};
        System.out.println(findDuplicateEle(arr));
    }
}

