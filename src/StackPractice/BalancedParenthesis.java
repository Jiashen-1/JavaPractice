package StackPractice;
import java.util.Stack;

public class BalancedParenthesis {
    public static boolean isBalanced(String s) {
        // code here

        Stack<Character> q = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i);

            if (a == '(') {
                q.push(')');
            } else if (a == '[') {
                q.push(']');
            } else if (a == '{') {
                q.push('}');
            }

            if (a == ')' || a == '}' || a == ']') {
                if (!q.isEmpty()) {
                    char next = q.pop();
                    if (next != a) return false;
                } else return false;
            }
        }

        return q.isEmpty();
    }
}
