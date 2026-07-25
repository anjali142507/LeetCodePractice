package StackAndQueue;

public class ImpleQueueUsingArr {
    public static class Queue{
        int size = 10000;
        int arr[] = new int[size];
        int front = 0;
        int rear = 0;

        void enqueue(int val){
            if(size == rear){
                System.out.println("Queue OverFlow");
                return;
            }
            arr[rear++] =val;
        }
        int dequeue(){
            if(isEmpty()){
                System.out.println("Queue UnderFlow");
                return -1;
            }
            return arr[front ++];
        }
        int peek(){
            if(isEmpty()){
                System.out.println("Queue is Empty");
                return -1;
            }
            return arr[front];
        }
        boolean isEmpty(){
            return front == rear;
        }
        int size(){
            return rear - front;
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        System.out.println( "Dequeue " + q.dequeue());
        System.out.println(q.peek());
        System.out.println(q.size());
        System.out.println(q.isEmpty());
    }
}
