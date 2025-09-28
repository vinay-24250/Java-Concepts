package Stack;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class NextGreaterElement {

    public static List<Integer> NGE(int arr[]){

        Stack<Integer> stk = new Stack<>();
        int n = arr.length;
        int[] ngeArray = new int[n];

        for(int i = n-1 ; i>=0 ; i--){
          while(! stk.isEmpty() && stk.peek() <= arr[i]){
              stk.pop();
          }
          if(stk.isEmpty()){
              ngeArray[i] = -1;
          }else{
              ngeArray[i] = stk.peek();
          }
          stk.push(arr[i]);
        }

        List<Integer> res = new ArrayList<>();
        for(int i : ngeArray){
            res.add(i);
        }
        return res;
    }

    public static void main(String[] args) {
        int arr[] = {7 , 2 ,8,9,6};
        System.out.println(NGE(arr));
    }
}
