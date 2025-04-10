package StackPractice;
import java.util.*;
import java.lang.StringBuilder;

public class ReverseString {
    public static String reverse(String S) {
        // code here
        Stack<Character> a = new Stack<>();
        //put in stack then  flip
        for(int i = 0; i < S.length(); i++) {
            a.add(S.charAt(i));
        }

        StringBuilder n = new StringBuilder();

        while(!a.isEmpty()) {
            n.append(a.pop());
        }

        return n.toString();
    }

    public static String reverseBetter(String s) {
        StringBuilder a = new StringBuilder();

        for(int i = s.length()-1; i >= 0; i--) {
            a.append(s.charAt(i));
        }

        return a.toString();
    }
}
