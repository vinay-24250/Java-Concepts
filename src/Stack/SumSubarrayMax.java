package Stack;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class SumSubarrayMax {

    public static int[] NGE(int arr[]){

        Stack<Integer> stk = new Stack<>();
        int n = arr.length;
        int[] nge = new int[n];

        for(int i=n-1;i>=0;i--){
            while(!stk.isEmpty() && arr[stk.peek()] < arr[i]){
                stk.pop();
            }
            nge[i] = stk.isEmpty() ? n : stk.peek();
            stk.push(i);
        }
        return nge;
    }

    public static int[] PGE(int arr[]){

        Stack<Integer> stk = new Stack<>();
        int n = arr.length;
        int[] pge = new int[n];

        for(int i=0;i<n;i++){
            while(!stk.isEmpty() && arr[stk.peek()] <= arr[i]){
                stk.pop();
            }
            pge[i] = stk.isEmpty()?-1:stk.peek();
            stk.push(i);
        }
        return pge;
    }

    public static  int subArrayMax(int arr[]){
        int n = arr.length;
        int[] nge = NGE(arr);
        int[] pge = PGE(arr);


        long result = 0;
        long MOD = (long) 1e9 + 7;

        for(int i=0;i<n;i++){
            long left = i - pge[i];
            long right = nge[i] - i;

            result = (result + (left * right * arr[i]))%MOD;

        }
        return (int)result;
    }

    public static void main(String[] args) {
        int arr[] ={1,3,2};
        System.out.println(subArrayMax(arr));
    }
}