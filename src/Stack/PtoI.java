package Stack;

import java.util.Stack;

public class PtoI {

     static boolean isOperator(char ch){
         return (ch == '+' || ch == '-' || ch == '*' || ch == '/' || ch == '^');
     }
    public static String PostToInfix(String s){

        Stack<String> st = new Stack<>();

        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);

            if(Character.isLetterOrDigit(c)){
                st.push(c + " ");
            }else if(isOperator(c)){
                String t1 = st.pop();
                String t2 = st.pop();
                String con = "(" + t2+c+t1 + ")";
                st.push(con);
            }
        }
         return st.peek().toString();
    }

    public static void main(String[] args) {

        String postfix = "abcd^e-fgh*+^*+i-";
        System.out.println("Postfix: " + postfix);
        System.out.println(PostToInfix(postfix));
    }

}
