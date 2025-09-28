package Common;

public class LL {

    Node head;

    public LL() {
        this.size = 0;
    }

    private int size;

    class Node{

        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
            size++;
        }
    }

    // add-first
    public void addFirst(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;

    }

    //add-last

    public void addLast(int data){

        Node newNode = new Node(data);
        if(head == null) {
            head = newNode;
            return;
        }

        Node currNode = head;

        while(currNode.next != null){
            currNode = currNode.next;
        }

        currNode.next = newNode;
    }

    //delete first
    public void deleteFirst(){
        if(head == null){
            System.out.println("List is empty");
        }
        size--;
        head = head.next;
    }

    //delete last
    public void deleteLast(){
        if(head == null){
            System.out.println("List is empty");
        }
        size--;
        if(head.next == null){
            head = null;
        }

        Node secondLast = head;
        Node last = head.next;

        while(last.next != null){
        last = last.next;
        secondLast = secondLast.next;
        }

        secondLast.next = null;

    }

    // print List
    public void printList(){
        if(head == null){
            System.out.println("List is empty");
        }

        Node currNode = head;

        while(currNode != null){
            System.out.print(currNode.data +  " -> ");
            currNode = currNode.next;
        }
        System.out.println("Null");
    }


    // size
    public int getSize(){
        return  size;
    }
// reverse by iteration
    public void reverseList(){

        if(head == null || head.next == null){
            return;
        }


        Node preNode = head;
        Node currNode = head.next;

        while(currNode != null){
            Node nextNode = currNode.next;
            currNode.next = preNode;
            preNode = currNode;
            currNode = nextNode;
        }

        head.next = null;
        head = preNode;
    }

    //add element at specific node
    public void add(Node previosNode , Node newNode){
        if(previosNode == null){
            System.out.println("List is empty");
        }
        newNode.next = previosNode.next;
        previosNode.next = newNode;
    }



    public static void main(String[] args) {
        LL list = new LL();
        list.addFirst(10);
        list.addFirst(20);
        list.addFirst(30);

        list.printList();

//        list.reverseList();

        list.printList();
    }
}
