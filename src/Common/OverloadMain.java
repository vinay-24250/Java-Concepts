package Common;

public class OverloadMain {

    public static void main(int args) {
        System.out.println("Overloaded int main menthod");
    }

    public static void main(double args) {
        System.out.print("Overloaded double main method");
    }

    public static void main(String[] args) {

        main(2);
        main(3.14);
    }
}
