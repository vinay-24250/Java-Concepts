package Common;

import java.util.HashSet;

public class IntermediateRecursion {


    public static void towerOFHanoi(int n, String src, String help, String dest) {
        if (n == 1) {
            System.out.print("transfer disk " + n + " from " + src + " to " + dest + "\n");
            return;
        }
        towerOFHanoi(n - 1, src, dest, help);
        System.out.println("transfer disk " + n + " from " + src + " to " + dest + "\n");
        towerOFHanoi(n - 1, help, src, dest);
    }

    public static void revString(String s, int i) {
        if (i < 0) return;

        System.out.print(s.charAt(i));
        revString(s, i - 1);
    }

    public static void subsequences(String str, int i, String newStr, HashSet<String> set) {

        if (i == str.length()) {
            if (set.contains(newStr)) {
                return;
            } else {
                System.out.println(newStr);
                set.add(newStr);
                return;
            }
        }

        char current = str.charAt(i);
        subsequences(str, i + 1, newStr + current, set);
        subsequences(str, i + 1, newStr, set);
    }

    public static String[] keypad = {".", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tu", "vwx", "yz"};

    public static void keypadCombination(String str, int i, String combi) {
        if (i == str.length()) {
            System.out.println(combi);
            return;
        }

        char current = str.charAt(i);
        String mapping = keypad[current - '0'];

        for (int j = 0; j < mapping.length(); j++) {

            keypadCombination(str, i + 1, combi + mapping.charAt(j));
        }

    }

    public static void main(String[] args) {
//        String src = "S";
//        String dest = "D";
//        String help = "H";
//      towerOFHanoi(10,src , help ,dest);

        String str = "2";
        keypadCombination(str, 0, "");
//        HashSet<String> set = new HashSet<>();
//        subsequences(str ,0 ,"" ,set);

    }
}
