package mystack;

import java.util.Scanner;

public class MyStack {

    public static void main(String[] args) {
    
//        Scanner S = new Scanner (System.in);
        Stack x = new Stack(5);
//        for (int i = 0; i <= x.getSize(); i++) {
//        int j = S.nextInt();
//        x.push(j);
//        x.print();
//        }
        
//        System.out.print("the size equle = ");
//        System.out.println(x.getSize());
//        System.out.println(x.isEmpty());
//        System.out.println(x.isFull());
        x.push(1);
        x.push(2);
        x.push(3);
        x.push(4);
        x.push(5);
        x.print();
        System.out.println(x.getSize());
        System.out.println(x.isEmpty());
        System.out.println(x.isFull());
        removElement(3, x);
        x.print();
    }
    
    public static void removElement(int x, Stack obj){
        int []temp = new int[obj.size];
        for (int i = 0; i < x; i++) {
            temp[i]=obj.pop();
        }
        obj.pop();
        
        for (int i = x-1; i >= 0; i--) {
            obj.push(temp[i]);
        }
    }
}
