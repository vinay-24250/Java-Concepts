package Common;

public class BackTracking {
    public static void printPermutaion(String str , String perm ,int idx){

        if(str.isEmpty()) {
            System.out.println(perm);
            return;
        }

        for(int i =0;i<str.length();i++){
            char current = str.charAt(i);
            String newStr = str.substring(0,i) + str.substring(i+1);
            printPermutaion(newStr , perm + current , idx +1);
        }


    }

    public static void main(String[] args) {
        printPermutaion("ABC" , "" , 0);
    }

}
