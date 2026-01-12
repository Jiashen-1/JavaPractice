package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Ptice {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(reader.readLine());
        String ans = reader.readLine();
        //adrian
        int a = 0;
        char a_ = 'A';
        for (int i = 0; i < N; i++) {
            if (a_ == ans.charAt(i)) a++;
            a_++;
            if (a_ == 'D') a_ = 'A';
        }
        // bruno
        int b = ans.charAt(0) == 'B' ? 1 : 0;
        int b_ = 0;
        char[] bb = {'A', 'B', 'C', 'B'};
        for (int i = 1; i < N; i++) {
            if (bb[b_] == ans.charAt(i)) b++;
            b_++;
            b_ %= 4;
        }
        //goran
        int c = 0;
        char c_ = 'C';
        for (int i = 0; i < N; i++) {
            if (c_ == ans.charAt(i)) c++;
            if (i % 2 == 1) {
                c_++;
                if (c_ == 'D') c_ = 'A';
            };
        }

        int max = Math.max(a, Math.max(b, c));
        System.out.println(max);
        if (a == max) System.out.println("Adrian");
        if (b == max) System.out.println("Bruno");
        if (c == max) System.out.println("Goran");
    }
}
