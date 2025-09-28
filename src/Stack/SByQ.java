package Stack;

import java.util.LinkedList;
import java.util.Queue;

public class SByQ {

    Queue<Integer> q = new LinkedList<>();

    public void push(int x){
        int s = q.size();
        q.add(x);
        for(int i=0 ;i<s;i++){
            q.add(q.peek());
            q.remove();
        }
    }

    public int pop(){
        if(q.isEmpty()){
            System.out.println("Empty");
        }
       int peek = q.peek();
        q.remove();
        return  peek;
    }

    public int size(){
        return q.size();
    }

    public static void main(String[] args) {

        SByQ s = new SByQ();
        s.push(10);
        s.push(20);
        s.push(30);

        System.out.println(s.pop());
    }
}
