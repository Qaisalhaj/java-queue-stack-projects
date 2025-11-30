/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public class Queue {
   private int front;
    private int size=0;
    private int [] arr = new int [size];
    
    public Queue( int size){
        this.size = size;
        arr = new int[size];
        front = -1;
    }
    public boolean isEmpty(){
        return this.front == 0;
    }
     public boolean isFull(){
         return this.size == arr.length;
     }
    public void enqueue (int x){
     if (isFull()){
         System.out.println("the queue is full"); 
     }
     int avail = (front+1)%arr.length;
     arr[avail] = x;
     size ++;
    }
public int dequeue (){
    if (this.isEmpty()){
        System.out.println("the queue is empty");
    }
    int temp = arr[front];
    arr[front]=0;
    front = (front + 1)%arr.length; 
    size--;
    return temp;
}
public int getsize(){
    return size;
}

    @Override
    public String toString() {
        return "Queue{" + "front=" + front + ", size=" + size + ", arr=" + arr + '}';
    }

}
