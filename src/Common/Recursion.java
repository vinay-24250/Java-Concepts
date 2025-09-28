package Common;

public class Recursion {

    public static void printNum(int n){

        if(n==6)
            return;

        System.out.println(n);
        printNum(n+1);
    }

    public static void sumOfN(int i , int n ,int sum){

        if(i==n){
            sum+=i;
        System.out.println(sum);
        return;
        }
      sum = sum+i;
        sumOfN(i+1 , n, sum);

    }

    public static int factorail(int N) {
        if (N == 0) {
            return 1;
        }
        return N * factorail(N - 1);
    }



public static void recFib(int a , int b ,int n){


    if (n == 0) return;

    int c = a + b;
    System.out.print(" " + c);
    recFib(b, c, n - 1);

}

    public static int powerCalc(int x, int n) {
        if (x == 0) {
            return 0;
        }
        if (n == 0) {
            return 1;
        }

//        int xPownm1 = powerCalc(x, n - 1);
//        int xPown = x * xPownm1;
//        return xPown;

        if(n % 2 ==0){
            return  powerCalc(x ,n/2) * powerCalc(x ,n/2);
        }else{
            return   powerCalc(x ,n/2) * powerCalc(x ,n/2) * x;
        }
    }

    public static int first = -1;  //static variable
    public static int last = -1;   //static variable


    public static void recFLOccurance(String str, int i, char key) {
        int n = str.length();
        if (i == n) {
            System.out.println(first);
            System.out.print(last);
            return;
        }
        char current = str.charAt(i);

        if (current == key) {
            if (first == -1) {
                first = i;
            }else {
                last = i;
            }
        }
        recFLOccurance(str, i + 1, key);

    }

    public static void checkSorted(int arr[]){
        int n = arr.length;
        for(int i=0 ;i<n-1 ;i++){
            if(arr[i] >= arr[i+1]){
                System.out.println(arr[i] + " is greater than or equal to " + arr[i+1]);

            }else{
                System.out.println("Array sorted");
            }
        }

    }

    public static boolean isSorted(int arr[] ,int i){

        if(i == arr.length -1){
            return true;
        }

        if(arr[i] >= arr[i+1]){
            return false;
        }else{
            return isSorted(arr , i+1);
        }

    }

    public static void moveAllX(String str , int i , int count , String newStr){
        int n = str.length();

        if(i == n){
            for(int c=0 ;c<count ;c++){
                newStr+='x';
            }
            System.out.println(newStr);
            return;
        }

        char current = str.charAt(i);

        if(current == 'x'){
            count ++;
            moveAllX(str ,i+1 , count , newStr);
        }else{
            newStr+=current;
            moveAllX(str ,i+1,count,newStr);
        }

    }
    public static boolean[] map = new boolean[26];

    public static void removeDuplicate(String str , int i , String newStr){

        if(i == str.length()){
            System.out.println(newStr);
            return;
        }

        char current = str.charAt(i);

        if(map[current - 'a']){
            removeDuplicate(str , i+1 , newStr);
        }else{
            newStr+=current;
            map[current - 'a'] = true;
            removeDuplicate(str , i+1 , newStr);
        }

    }

    public static void printNtoOne(int n){
        if(n==0){
            return;
        }

        System.out.println(n);
        printNtoOne(n-1);
    }

    public static void printOneToN(int n) {
        if (n == 0) return;
        printOneToN(n - 1);
        System.out.println(n);

    }


    public static void main(String[] args) {

//        removeDuplicate("zbadabfg" ,0 ,"");
//        moveAllX("abxcdxd" , 0 , 0 ,"");
         printOneToN(5);

//        int[] a = {1 ,10 ,4 ,5 ,6};
//
//
//       boolean res =  isSorted(a ,0);
//       System.out.println(res);

//        Scanner sc = new Scanner(System.in);
//        int x = sc.nextInt();
//        int n = sc.nextInt();
//
//        int res = powerCalc(x, n);
//        System.out.print(res);

    }
}
