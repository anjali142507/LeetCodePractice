package StackAndQueue;

import java.util.LinkedList;
import java.util.Queue;

public class ImpleStackUsingQueue {
    static class Stack{
        Queue<Integer> q = new LinkedList<>();
        void push(int val){
            q.add(val);
             for(int i = 0; i < q.size() - 1; i++){
                 q.add(q.remove());
             }
        }
        int pop(){
            return q.remove();
        }
        int top(){
            return q.peek();
        }
       int size(){
            return q.size();
       }
    }

    public static void main(String[] args) {
        Stack st = new Stack();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);

        System.out.println(st.top());
        System.out.println(st.size());
        System.out.println(st.pop());
        System.out.println(st.top());
        System.out.println(st.size());
    }
}
