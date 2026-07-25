package StackAndQueue;
//Implement Stack using Array
public class ImpleStackUsingArr {
    public static class Stack{
        int size = 10000;
        int arr[] = new int[size];
       int top = -1;

        void push(int val){
            if(top == size -1 ) {
                System.out.println("Stack OverFlow");
                return;
            }
                top++;
                arr[top] = val;
//            arr[++top] = val;
            }
            int pop(){
        if(top == -1){
            System.out.println("Stack UnderFLow");
            return -1;
        }
//                int val = arr[top];
//                top--;
//                return val;
                return arr[top--];
            }
            int top(){
            if(top == -1 ){
                System.out.println("Stack is Empty");
                return -1;
            }
             return  arr[top];
            }
            int size(){
            return top+1;
            }

            boolean isEmpty(){
            return top ==-1;
            }
    }

    public static void main(String[] args) {
        Stack st = new Stack();
       st.push(1);
       st.push(2);
       st.push(3);
       st.push(4);

        System.out.println(st.pop());
        System.out.println(st.top());
        System.out.println(st.size());
    }
}
