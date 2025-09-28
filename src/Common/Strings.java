package Common;

import java.util.Scanner;

public class Strings {

    public static void printStr(String str){
        System.out.println(str);
    }

    public static void getBit(int num , int pos){

        int bitMask = 1 << pos;
        int res = bitMask & num ;
        System.out.println("Result is " + res);
        if (res == 0) {
            System.out.println("bit was zero");
        } else {
            System.out.println("bit was one");
        }
    }

    public static void setBit(int num , int pos){
        int bitMask = 1<<pos;
        int res = bitMask | num ;
        System.out.println("Result is " + res);
        if (res == 0) {
            System.out.println("bit was zero");
        } else {
            System.out.println("bit was one");
        }
    }

    public static void clearBit(int num , int pos){

        int bitMask = 1<<pos;
        int notBitMask = ~(bitMask);

        int res = notBitMask & num;
        System.out.println(res);
    }

    public static void firstLastOccurance(String str , char key){
        int n = str.length();

        int first = -1;
        int last = -1;
        for(int i=0;i<n;i++){
            if(key == str.charAt(i)){
                if(first == -1) {
                    first = i;
                }
                last = i ;
            }

        }
        System.out.print(first + " " + last);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder("Patidar");

        String s = "abcdabca";
        char k = 'a';

        firstLastOccurance(s ,k);
//       sb.insert(0,'P');
//       sb.append(" Vinay");
//       sb.length();
//        System.out.println(sb.length());
//        for(int i = sb.length()-1 ;i>=0 ;i--){
//            System.out.print(sb.charAt(i));
//        }

//        int n = 5;
//        int pos = 1;
//
//        int oper = sc.nextInt();
//
//        if(oper == 1){
//            setBit(n,pos);
//        }else{
//            clearBit(n,pos);
//        }


//        String s1 = sc.nextLine();
//        String s2 = s1.substring(6 ,s1.length());
//
//        System.out.println(s2);
//        if(s1.compareTo(s2) == 0){
//            System.out.println("s1 is equal to s2");
//        }else if(s1.compareTo(s2) >= 0){
//            System.out.println("s1 is greater");
//        }else{
//            System.out.println("s2 is greater");
//        }


//        for(int i =0 ;i<s.length() ; i++){
//            System.out.println(i + " : " +s.charAt(i));
//        }
    }
}
