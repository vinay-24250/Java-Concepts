package Stack;

public class Totalwater {

    public static int totalWater(int arr[]) {

        int leftMax = 0, rightMax = 0, total = 0;
        int n = arr.length;
        int l = 0;
        int r = n - 1;

        while(l < r){
            if(arr[l] <= arr[r]){
                if(leftMax > arr[l]){
                    total+=leftMax - arr[l];
                }else{
                    leftMax = arr[l];
                }
                l++;
            }else{
                if(rightMax > arr[r]){
                    total += rightMax-arr[r];
                }else{
                    rightMax=arr[r];
                }
                r--;
            }
        }
        return total;
    }

    public static void main(String[] args) {
          int arr[] ={0,1,0,2,1,0,1,3,2,1,2,1};
          System.out.println(totalWater(arr));
    }
}
