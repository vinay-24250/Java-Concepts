package Collection_Framework;

import java.util.*;

public class Hashmap {

    public static void main(String[] args) {

        HashMap<Integer , String> map = new HashMap<>();

        map.put(1 , "Vinay");
        map.put(2 ,"Aditi");

       for(Map.Entry<Integer, String>e : map.entrySet()) {

           System.out.println(e.getKey() + " -> " + e.getValue());
       }

       Set<Integer> keys = map.keySet();

       for(int key : keys){
           System.out.println(key + " -> " + map.get(key));
       }

    }
}
