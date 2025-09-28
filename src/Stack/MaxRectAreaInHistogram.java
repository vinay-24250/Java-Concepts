package Stack;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class MaxRectAreaInHistogram {

//    public static List<Integer> PSE(int arr[]) {
//
//        int n = arr.length;
//        int[] pse = new int[n];
//
//        Stack<Integer> stk = new Stack<>();
//
//        for (int i = 0; i < n; i++) {
//            while (!stk.isEmpty() && arr[stk.peek()] >= arr[i]) {
//                stk.pop();
//            }
//            pse[i] = stk.isEmpty() ? -1 : stk.peek();
//            stk.push(i);
//        }
//
//        List<Integer> list = new ArrayList<>();
//        for(int x : pse){
//            list.add(x);
//        }
//        return list;
//    }
//
//    public static List<Integer> NSE(int arr[]) {
//
//        int n = arr.length;
//        int[] nse = new int[n];
//
//        Stack<Integer> stk = new Stack<>();
//
//        for (int i = n-1; i >=0 ; i--) {
//            while (!stk.isEmpty() && arr[stk.peek()] >= arr[i]) {
//                stk.pop();
//            }
//            nse[i] = stk.isEmpty() ? n : stk.peek();
//            stk.push(i);
//        }
//
//        List<Integer> list = new ArrayList<>();
//        for(int x : nse){
//            list.add(x);
//        }
//        return list;
//    }
//
//    public static int maxHistArea(int arr[]){
//        int MaxArea =0;
//        int area;
//        int[]
//        for(int i=0;i<arr.length;i++){
//            area = arr[i] * (NSE(arr[i]) -pse -1)
//        }
//    }

    public static int MaxAreaHist(int arr[]){
        Stack<Integer> stk = new Stack<>();
        int n = arr.length;
        int area;
        int maxArea=0;
        int element;
        int nse ,pse;
        for(int i=0;i<n;i++){
            while(!stk.isEmpty() && arr[stk.peek()] > arr[i]){
                element = stk.peek();
                System.out.println(stk.peek());
                stk.pop();
                nse = i;
                pse = stk.isEmpty()?-1:stk.peek();
                area = arr[element] * (nse - pse -1);
                maxArea = Math.max(area , maxArea);
             }
            stk.push(i);
        }
        while(!stk.isEmpty()){
            System.out.println(stk.peek());
            element = stk.pop();
            nse = n;
            pse = stk.isEmpty()?-1:stk.peek();
            area = arr[element] * (nse -pse -1);
            maxArea = Math.max(area, maxArea);

        }
        return maxArea;
    }

    public static void main(String[] args) {
        int arr[] ={2,1,5,6,2,3};
        System.out.println(MaxAreaHist(arr));
    }
}
