package Stack;

import java.util.Stack;

public class InfixToPostfix {

    static int precedence(char ch) {
        switch (ch) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            case '^':
                return 3;
        }
        return -1;
    }


    public static String ItoP(String s){

        Stack<Character> st = new Stack<>();
        StringBuilder ans = new StringBuilder();
        int n = s.length();

        for(int i=0;i<n;i++){
            char ch = s.charAt(i);

            if(Character.isLetterOrDigit(ch)){
                ans.append(ch);
            }else if(ch == '(') st.push(ch);

            else if(ch == ')'){
                 while(!st.isEmpty() && st.peek() != '('){
                     ans.append(st.pop());
                 }
                 st.pop();
            }else{
                while(!st.isEmpty() && precedence(ch) <= precedence(st.peek())){
                    ans.append(st.pop());
                }
                st.push(ch);
            }
        }
        while(!st.isEmpty()){
            ans.append(st.pop());
        }
        return ans.toString();
    }

    public static void main(String[] args) {

        String exp = "a+b*(c^d-e)^(f+g*h)-i";
        System.out.println("Infix: " + exp);
        System.out.println("Postfix: " + ItoP(exp));

    }

}
