package Stack;

class  Node{

    public Node(int data) {
        this.data = data;
        this.next = null;
    }

    int data;
    Node next;
}

public class SByLL {

    private static Node top;

    public SByLL(){
        this.top=null;
    }

    public void push(int x){
        Node newNode = new Node(x);
        newNode.next = top;
        top = newNode;
    }

    public int pop(){
        if(top == null) return -1;
         int popped = top.data;
         top = top.next;
         return popped;

    }

    public int size(){
        int count = 0;
        Node temp = top;
        while(temp != null){
            count++;
            temp = temp.next;
        }
        return count;

    }

    public int top(){
        if(top == null) return -1;

        int topVal = top.data;
        return topVal;
    }

    public static void main(String[] args) {
        SByLL s = new SByLL();

        s.push(20);
        s.push(30);
        s.push(40);

        s.pop();
System.out.println(s.top());
//        while(s.size() != 0){
//            System.out.println(s.pop() + " ");
//
//        }
    }

}
