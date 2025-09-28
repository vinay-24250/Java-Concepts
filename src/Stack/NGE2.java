package Stack;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class NGE2 {

    public static List<Integer> NGE2(int arr[]){

        Stack<Integer> stk = new Stack<>();
        int n = arr.length;
        int[] ngeArray = new int[n];

        for(int i = 2*n-1 ; i>=0 ; i--){
            while(!stk.isEmpty() && stk.peek() <= arr[i % n]){
                stk.pop();
            }
            if(i <n){
                 ngeArray[i] = stk.isEmpty() ? -1 : stk.peek();
            }
            stk.push(arr[i % n]);
        }

        List<Integer> res = new ArrayList<>();
        for(int i : ngeArray){
            res.add(i);
        }
        return res;
    }

    public static void main(String[] args) {
        int arr[] = {2,6,4,8,5};
        System.out.println(NGE2(arr));
    }
}
