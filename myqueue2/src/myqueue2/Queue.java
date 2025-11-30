package myqueue2;

public class Queue {
    private int front=0;
    private int size=0;
    private int [] arr = new int [size];
    
    public Queue( int size){
        arr = new int[size];
   
    }
    public boolean isEmpty(){
        return size == 0;
    }
     public boolean isFull(){
         return size == arr.length;
     }
    public void enqueue (int x){
     if (isFull()){
         System.out.println("the queue is full"); 
     }
     int avail = (front+size)%arr.length;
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

public void print (){
    for (int i = 0; i < arr.length; i++) {
        
    }
}

}

