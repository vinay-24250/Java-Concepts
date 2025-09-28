package Stack;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

public class NST {

    public static List<Integer> PreSmallestElement(int arr[]) {
        Stack<Integer> stk = new Stack<>();
        int n = arr.length;
        int[] nst = new int[n];

        for (int i = 0; i < n; i++) {
            while (!stk.isEmpty() && stk.peek() >= arr[i]) {
                stk.pop();
            }

            if (stk.isEmpty()) {
                nst[i] = -1;
            } else {
                nst[i] = stk.peek();
            }
            stk.push(arr[i]);

            }
        List<Integer> res = new ArrayList<>();
        for (int x : nst) {
            res.add(x);

        }
        return res;
    }

    public static void main(String[] args) {

        int arr[] = {7 ,2,5,4,10,7};
        System.out.println(PreSmallestElement(arr));
    }
}
