package Collection_Framework;

import java.util.ArrayList;

public class Array_List {

    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(10);
        list.add(20);
        list.set(2 ,5);

            System.out.println(list);

            list.remove(2);


    }

}
