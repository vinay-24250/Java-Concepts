package DSA;

import java.util.Arrays;
import java.util.Collections;

public class Sorting {


    public static void selectionSort(int arr[]){

        for(int i =0 ;i< arr.length-1; i++){


            int minIndex = i;

            for(int j=i+1 ;j<arr.length; j++ ){

                if(arr[minIndex] > arr[j]){
                    minIndex  = j;
                }
            }
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }

    public static void insetionSort(int arr[]){
        for(int i=1 ;i<arr.length;i++){
            int key = arr[i];
            int j =i-1;

            while( j >= 0 && arr[j] > key ){
                arr[j+1] = arr[j];
                j--;
            }

            arr[j+1] = key;
        }

    }

    public static void main(String[] args) {

        int arr[] = {5 ,2,7,3,8};

       insetionSort(arr);

        for(int i=0 ;i<arr.length ;i++){
            System.out.print(arr[i] + " ");
        }

    }
}
