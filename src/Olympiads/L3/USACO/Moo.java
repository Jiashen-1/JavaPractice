package Olympiads.L3.USACO;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Moo {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int l = Integer.parseInt(reader.readLine());
        String s = reader.readLine();
        int next;
        char[] c = {'m', 'o', 'o'};
        int amount = 0;

        if (s.length() == 1) {
            if (s.charAt(0) == 'o' || s.charAt(0) == 'm') {
                System.out.println("yes");
            } else {
                System.out.println("no");
            }
        }

        if (s.charAt(0) == 'o' && s.charAt(1) == 'm') {
            next = 1;
            amount = 2;
        } else if (s.charAt(0) == 'o' && s.charAt(1) == 'o') {
            next = 0;
            amount = 1;
        } else if (s.charAt(0) == 'm') {
            next = 2;
            amount = 1;
        } else {
            System.out.print("no");
            return;
        }

        for (int i = 2; i < s.length(); i++) {
            if (c[next] != s.charAt(i)) {
                System.out.println("no");
                return;
            } else {
                if (next == 0) {
                    amount++;
                }

                next++;
                if (next == 3) {
                    next = 0;
                }
            }
        }

        System.out.println(amount <= l ? "yes" : "no");
    }
}
