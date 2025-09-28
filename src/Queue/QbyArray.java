package Queue;

public class QbyArray {

    private int start;
    private int end;
    private int maxSize;
    private int[] arr;
    private int currentSize;

    public QbyArray(int size) {
        start = -1;
        end = -1;
        currentSize = 0;
        maxSize = size;
        arr = new int[maxSize];
    }

    public void push(int x) {
        if (currentSize == maxSize) return;

        if (currentSize == 0) {
            start++;
            end++;
        } else {
            end = (end + 1) % maxSize;
        }
        arr[end] = x;
        currentSize += 1;
    }

    public int pop() {
        if (currentSize == 0) return -1;

        int el = arr[start];

        if (currentSize == 1) {
            start = -1;
            end = -1;
        } else {
            start = (start + 1) % maxSize;
        }
        currentSize--;
        return el;
    }

    public int top(){
        if(currentSize == 0) return -1;
        return arr[start];
    }

    public int getCurrentSize() {
        return currentSize;
    }

    public static void main(String[] args) {
        QbyArray q = new QbyArray(10);

        q.push(20);
        q.push(30);
        q.push(40);
        q.pop();

        for(int i=0;i<=q.getCurrentSize();i++){
            System.out.println(q.pop());
        }
    }
}
