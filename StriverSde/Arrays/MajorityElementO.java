package Arrays;
/* Optimal
  TC - O(N) + O(N)
  SC - O(1)
 */
public class MajorityElementO {
    public static int majorityElement(int []v){
        int n = v.length;
        int count  = 0; //count
        int ele = 0;//element

        //applying the algorithm:
        for(int i = 0; i < n; i++){
            if(count == 0){
                count = 1;
                ele = v[i];
            }else if(ele == v[i]){
                count++;
            }else{
                count --;
            }
        }
        //check if the stored element is the majority element:
        int count1 = 0;
        for(int i = 0; i < n; i++){
          if(v[i] == ele){
              count1++;
          }
          if(count1 > (n/2)){
              return ele;
          }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {2, 2, 1, 1, 1, 2, 2};
        int ans = majorityElement(arr);
        System.out.println(ans);
    }
}

