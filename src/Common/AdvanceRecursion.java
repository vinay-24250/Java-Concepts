package Common;

import java.util.ArrayList;

public class AdvanceRecursion {

    public static void strPermutaion(String str, String permutation) {
        if (str.length() == 0) {
            System.out.println(permutation);
            return;
        }
        for (int i = 0; i < str.length(); i++) {
            char current = str.charAt(i);

            String newStr = str.substring(0, i) + str.substring(i + 1);
            strPermutaion(newStr, permutation + current);

        }

    }

    public static int totalPaths(int i ,int j ,int n ,int m){

       if(i == n || j == m){
           return 0;
       }
        if(i == n-1 && j == m-1){
            return 1;
        }

        int down = totalPaths(i+1 , j ,n ,m);
        int right = totalPaths(i ,j+1 ,n ,m);

        return down+right;

    }
    private static void printSubsets(ArrayList<Integer> subset) {

        for(int i=0;i<subset.size();i++){
            System.out.print(subset.get(i) + " ");
        }
        System.out.println();
    }

    public static void setSubsets(int n , ArrayList<Integer> subset){


        if(n<=0){
            printSubsets(subset);
            return;
        }

        subset.add(n);
        setSubsets(n-1 , subset);

        subset.remove(subset.size()-1);
        setSubsets(n-1 ,subset);

    }


    public static void main(String[] args) {

//       int res = totalPaths(0 ,0 ,3 ,3);
//       System.out.println(res);
        ArrayList<Integer> set = new ArrayList<>();
        int n =3;
        setSubsets(n , set);


    }


}
