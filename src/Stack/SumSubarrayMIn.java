package Stack;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class SumSubarrayMIn {

    public static int[] NSE(int arr[]){

        Stack<Integer> stk = new Stack<>();
        int n = arr.length;
        int[] nse = new int[n];

        for(int i=n-1;i>=0;i--){
            while(!stk.isEmpty() && arr[stk.peek()]>=arr[i]){
                stk.pop();
            }
            nse[i] = stk.isEmpty() ? n : stk.peek();
            stk.push(i);
        }
        return nse;
    }

    public static int[] PSE(int arr[]){

        Stack<Integer> stk = new Stack<>();
        int n = arr.length;
        int[] pse = new int[n];

        for(int i=0;i<n;i++){
            while(!stk.isEmpty() && arr[stk.peek()] >= arr[i]){
                stk.pop();
            }
            pse[i] = stk.isEmpty()?-1:stk.peek();
            stk.push(i);
        }
        return pse;
    }

    public static  int subArrayMins(int arr[]){
        int n = arr.length;
        int[] nse = NSE(arr);
        int[] pse = PSE(arr);


        long result = 0;
        long MOD = (long) 1e9 + 7;

        for(int i=0;i<n;i++){
            long left = i - pse[i];
            long right = nse[i] - i;

            result = (result + (left * right * arr[i]))%MOD;

        }
        return (int)result;
    }

    public static void main(String[] args) {
         int arr[] ={1,2,5,3,4};
         System.out.println(subArrayMins(arr));
    }
}