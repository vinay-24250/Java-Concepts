package Common;

import java.util.Scanner;

public class Functins {

    public static int greater(int a, int b) {

        if (a > b) {
            return a;
        } else {
            return b;
        }
    }

    public static double circum(float r) {
        double result = 2 * 3.14 * r;
        return result;
    }

    public static int power(int base, int pow) {
        if (pow == 0) return 1;
        return base * power(base, pow - 1);
    }

    public static int gcd(int a, int b) {

        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    public static void Newfibbonacci(int n){
        int a= 0 , b=1;
        if(n==0) return;
        if(n==1) System.out.print(a);

        System.out.print(a + " " + b);

        for(int i=2 ;i<n;i++) {
            int next = a + b;
            System.out.print(" " + next);
            a = b;
            b = next;
        }
    }



    public static void fibbonacci(int N) {
        int a = 0, b = 1;
        System.out.print(a + " " + b);

        for (int i = 2; i < N; i++) {
            int next = a + b;
            System.out.print(" " + next);
            a = b;
            b = next;
        }
    }

    public static void TwoDArray(int a[][], int n, int m ) {

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }


    public static void SearchTwoDArray(int a[][], int n, int m , int key ) {

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if(a[i][j] == key){
                    System.out.print(key + " Found at (" + i + " , " + j+")");
                }
            }

        }

    }



    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[][] arr = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.print("enter key : ");
        int k = sc.nextInt();
        SearchTwoDArray(arr, n, m, k);





















//            double result = circum(a);
//            System.out.println(result);
//        int a = 9;
//        do{
//            System.out.println("Hello");
//        }while(a == 9);


    }

}


//   gcd(13 , 6)
//    13 % 6 = 1  = >  (6 ,1)
//    6 % 1  =>  (1 ,0)