package Common;

public class Pattern {

    public static void main(String[] args) {

        int n=8;
        for(int i=1;i<=n;i++){
            for(int j=1 ;j<=n;j++) {
                if(j==1 || j==8 || i==j || i == 4 || i ==5 || i+j == 9)
                System.out.print("* ");

                else{ System.out.print("  ");}
            }
            System.out.println();

        }
    }
}
