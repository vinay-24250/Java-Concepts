package Common;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

//    public static int factorial(int n) throws StackOverflowError{
//
//        if(n==0 || n==1){
//            return 1;
//        }
//        return n * factorial(n-1);
//    }

     public static int oddSum(int a[] ,int n){

        int sum =0;
        for(int i=0 ;i<n ;i++){
            if(a[i]%2!=0){
                sum+=a[i];
            }

        }

         return sum;
     }
     public static boolean map[] = new boolean[26];

     public static void removeDuplicate(String str , String newStr){

         for(int i =0 ;i<str.length() ;i++){
           char current = str.charAt(i);
           if(!map[current - 'a']){
               newStr+=current;
               map[current - 'a'] = true;
           }
         }
         System.out.println(newStr);

     }

    public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    System.out.println("Enter size ");

    removeDuplicate("abdabdsfs" ,"");
//    int n = sc.nextInt();
//    int[] arr = new int[n];
//
//    for(int i=0;i<n;i++){
//        arr[i] = sc.nextInt();
//    }
//
//    System.out.println(oddSum(arr ,n));

//        int age = 18 ;
//        if(age < 18)
//            System.out.println("Not eligible");
//        else
//            System.out.println("Eligible");

// System.out.println("enter operator");
// String n = sc.next();
//        switch(n){
//            case "+" : System.out.println(a+b);
//                    break;
//
//            case "-": System.out.println("Hello");
//            break;
//        }


    }
}