package Queue;

import java.util.Stack;

public class QByS {

    Stack<Integer> s1 = new Stack<>();
    Stack<Integer> s2 =  new Stack<>();

    void push(int x) {

        while (!(s1.isEmpty())) {
            s2.push(s1.peek());
            s1.pop();
        }
        s1.push(x);
        while (!(s2.isEmpty())) {
            s1.push(s2.peek());
            s2.pop();
        }
    }

    public int pop(){
        if(s1.isEmpty())
        {
            return -1;
        }
            return s1.pop();
    }

    public int peek(){
        if(s1.isEmpty()){
            return -1;
        }
            return s1.peek();
    }

    public static void main(String[] args){

        QByS q = new QByS();

        q.push(10);
        q.push(20);

        System.out.println(q.peek());

    }
}
