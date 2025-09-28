package Stack;

import java.awt.*;
import java.util.Stack;

public class MinStack {

    Stack<Integer> stk = new Stack<>();
    private int min = Integer.MAX_VALUE;

    public void push(int x){
        if(stk.isEmpty()) {
            stk.push(x);
            min = x;
        }else if(x > min){
            stk.push(x);
        }else{
            stk.push(2 * x - min);
            min = x;
        }
    }

    public int pop(){
        if(stk.isEmpty()) return -1;

        int n = stk.pop();

        if(n < min){
            int preMin = 2 * min - n;
            min = preMin;
        }
        return n;
        }
    public int getMin(){
        return min;
    }

    public int top(){
        if(stk.isEmpty()) return -1;

        if(stk.peek() > min) return stk.peek();
        else return min;
    }

    public static void main(String[] args) {

        MinStack st = new MinStack();
        st.push(6);
        st.push(8);
        st.push(10);
        st.pop();
      int min =  st.getMin();
      System.out.println("Minimum is : " + min);

        System.out.println("Top element is : " + st.top());

    }
}

