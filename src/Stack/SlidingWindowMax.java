package Stack;

import java.awt.*;
import java.util.*;
import java.util.List;

public class SlidingWindowMax {

    public static List<Integer> findMax(int arr[] ,int k){
        List<Integer> ans = new ArrayList<>();
        Deque<Integer> q = new ArrayDeque<>();
        int n = arr.length;
        for(int i=0;i<n;i++){
            if(!q.isEmpty() && q.peekFirst() <= i-k){
                q.pollFirst();
            }
            while(!q.isEmpty() && arr[q.peekLast()] <= arr[i]){
                 q.pollLast();
            }
            q.offerLast(i);
        if(i >= k-1){
            ans.add(arr[q.peekFirst()]);
        }
        }
return ans;

    }

    public static void main(String[] args) {
        int arr[] = {1,3,-1,-3,5,3,6,7};
        int k = 3;
        System.out.println(findMax(arr , k));
    }
}
