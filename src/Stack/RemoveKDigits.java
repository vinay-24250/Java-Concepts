package Stack;

import java.util.Stack;

public class RemoveKDigits {

    public static String removeKDigits(String nums ,int k){

        Stack<Integer> stk = new Stack<>();
        for(char ch : nums.toCharArray()){
            int digit = ch -'0';
            while(!stk.isEmpty() && k > 0 && stk.peek() > digit){
                stk.pop();
                k--;
            }
            stk.push(digit);
        }

        while(k>0 && !stk.isEmpty()){
            stk.pop();
            k--;
        }

        StringBuilder sb = new StringBuilder();
        for(int c : stk){
            sb.append((char) (c + '0'));
        }
        while (sb.length() > 0 && sb.charAt(0) == '0') {
            sb.deleteCharAt(0);
        }

        return  sb.length()==0?"0" : sb.toString();
    }

    public static void main(String[] args) {
        String str = "0241351";
        System.out.println(removeKDigits(str , 3));
    }
}
