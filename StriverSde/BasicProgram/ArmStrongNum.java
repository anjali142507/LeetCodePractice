package BasicProgram;

public class ArmStrongNum {
    public static void main(String[] args) {

        int num = 153;
        int temp = num;
       int length = 0;
        while(temp != 0){
            length +=1;
            temp = temp/10;
        }
        int temp2 = num;
        int arm = 0, rem;
        while(temp2 != 0){

            int mul = 1;
            rem = temp2%10;
            for(int i =1 ; i <= length; i++){
                mul = mul * rem;
            }
            arm = arm + mul;
            temp2 = temp2 / 10;
        }
        if(arm == num){
            System.out.println("NUm is armstrong");
        }else{
            System.out.println("NOt a armstrong");
        }
    }
}
