package Stack;

import java.util.Stack;

public class SByArray {

    private int maxSize;
    private int top;
    private int arr[];


    public SByArray(int size) {
        top = -1;
        maxSize = size;
        arr = new int[maxSize];
    }

    public void push(int x) {
        if (top == maxSize - 1) return;
        top++;
        arr[top] = x;
    }

    public int top() {
        if (top == -1) return -1;
        return arr[top];
    }

    public int pop() {
        if (top == -1) return -1;
        return arr[top--];
    }

    public int size(){
        return top+1;
    }

    public static void main(String[] args) {

       SByArray s = new SByArray(10);

        s.push(10);
        s.push(20);
        s.push(30);

        s.pop();

        System.out.println(s.size());

        for(int i=0;i<10;i++){
            System.out.println(s.pop());
        }

    }
}

