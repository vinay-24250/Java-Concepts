package Queue;

class Node{
    int data;
    Node next;

    public Node(int data){
        this.data = data;
        this.next = null;
    }
}
public class QByLL {

    Node start = null;
    Node end = null;
    int size = 0;

    public QByLL(){
        this.start = null;
        this.end = null;
    }

    public void push(int x){
        Node n1 = new Node(x);

        if(start == null && end == null){
            start = n1;
            end = n1;
        }else{
            end.next = n1;
            end = n1;
        }
    }

    public  int pop(){
        int val = start.data;
        start = start.next;
        return val;
    }

    public int size() {
        int count = 0;
        Node temp = start;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    public boolean isEmpty(){
        return start == null;
    }


    public static void main(String[] args) {

        QByLL q = new QByLL();

        q.push(20);
        q.push(30);
        q.push(40);

        while(!(q.isEmpty())){
            System.out.println(q.pop() + " ");
        }

    }
}
