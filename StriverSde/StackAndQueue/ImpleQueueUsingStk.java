package StackAndQueue;

import java.util.Queue;
import java.util.Stack;

public class ImpleQueueUsingStk {
    static class Queue{
        Stack<Integer> input = new Stack<>();
        Stack<Integer> output = new Stack<>();

        public Queue(){

        }
        public void push(int val){
            System.out.println(val);
            input.push(val);
        }
        public int pop(){
            if(output.empty()){
                while(input.empty() == false){
                    output.push(input.peek());
                    input.pop();
                }
            }
            int val = output.peek();
            output.pop();
            return val;
        }
    }
}
