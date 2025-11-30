package mystack;

public class Stack<E> {
    class Node<E>{
        private E element;
        private Node <E> next;
        
        public Node (E element ,Node <E> next){
            this.element=element;
            this.next=next;
        }
        public E getElement(){
            return element;
        }
        public void setElement(E Element){
            this.element=Element;
        }
        public Node<E> getNext(){
            return next;
        }
        public void setNext(Node <E> n){
            next = n;
        }
        public String show(){
            return "Node{" + "the element = " + element + "}";
        }
    }
     public int Top;
     public int size;
     public int [] arr ;
     
     public Stack (int size){
         arr = new int [size];
         this.size = size;
         Top= -1;
     }
     
     private void resize (){
int [] temp = new int[size*2];

for (int i = 0;i <=Top;i++){
temp[i]=arr[i];
}
arr = temp;
}

     
     public boolean isEmpty(){
         return this.Top==-1;
     }
     public boolean isFull(){
         return this.Top == arr.length-1;
     }
     
     public int pop(){
         if(isEmpty()){
             System.out.println("the Stack is empty");
         }
         int temp = arr[Top];
         Top = Top -1;
             return temp;
         //return arr[Top--];
     }
     public void push(int x){
         if(isFull()){
             System.out.println("the Stack is Full");
             resize();
         }else{
             arr[++Top] = x;
             //System.out.println(arr[++Top]);
         }
     }
     public int getSize(){
         return Top;
     }
     public void print(){
         for (int i = 0; i <= Top; i++) {
             System.out.println(arr[i] + "");
             
         }
     }
}
