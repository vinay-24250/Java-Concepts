package Common;

import javax.swing.plaf.synth.SynthTextAreaUI;
import java.util.HashMap;
import java.util.Map;

public class MaxSubarraySum {

    //Brute force
    public static int subarraySum(int arr[]){
        int n=arr.length;
        int maxSum = Integer.MIN_VALUE;
        for(int start=0;start<n;start++){
            int currSum =0;
            for(int end =start;end<n;end++){
                currSum+=arr[end];
                maxSum = Math.max(maxSum ,currSum);
            }
        }
        return maxSum;
    }

    public static int maxSum(int arr[]){

        int n=arr.length;
        int currSum=0;
        int maximumSum = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            currSum+=arr[i];
            if(currSum < 0){
                currSum =0;
            }
            maximumSum = Math.max(maximumSum,currSum);
        }
        return maximumSum;
    }

    public static int subarraySumEqualsK(int arr[] ,int target){
        int n= arr.length;
        int count =0;
        for(int i=0;i<n;i++){
            int sum=0;
            for(int j=i;j<n;j++) {
                sum += arr[j];
                if (sum == target) {
                    count++;
                }
            }
        }
        return count;
    }

    public static int subarraySumPrefixSum(int[] arr, int target){
        Map<Integer , Integer> map = new HashMap<>();
        int prefixSum = 0;
        int count =0;
        map.put(0,1);
        for(int i=0;i<arr.length;i++){
           prefixSum += arr[i];
           int remove = prefixSum-target;
           if(map.containsKey(remove)){
               count+=map.get(remove);
           }
           map.put(prefixSum , map.getOrDefault(prefixSum ,0) +1);
        }
        return count;
    }

    public static int maxLength(int arr[] ,int k){
        Map<Integer ,Integer> map = new HashMap<>();
        int maxLen =0;
        int sum =0;
        int start =-1;
        int end =-1;

        for(int i=0;i<arr.length;i++){
            sum += arr[i];
            int rem = sum - k;
            if(sum == k){
                maxLen = i+1;
                if(maxLen > i+1){
                    start=0;
                    end=i;
                }
            }
            if(map.containsKey(rem)) {
                int len = (i - map.get(rem));
                if(len > maxLen) {
                    maxLen = len;
                    start = map.get(rem) + 1;
                    end = i;
                }
            }
            if(!map.containsKey(sum)){
                map.put(sum ,i);
            }
        }

        if(maxLen == 0) System.out.println("No subarray equal sum k exists");
        else{
            for(int i=start;i<=end;i++){
                System.out.print(arr[i] + " ");
            }
        }
        System.out.println();
        return maxLen;
    }

    public static int maxSumSliding(int arr[] ,int k){
        int i=0;
        int sum = arr[0];
        int maxLen =0;
        for(int j=1;j<arr.length;j++){
            sum += arr[j];

            while(sum > k && i<=j){
                sum -= arr[i];
                i++;
            }

            if(sum == k){
                int len = (j-i)+1;
                maxLen = Math.max(maxLen,len);
            }
        }
        return maxLen;
    }

    public static void main(String[] args) {
        int arr[] ={1,2,3,1,1,1,4,2,3,-1};
        System.out.print(maxSumSliding(arr , 6));

    }
}
