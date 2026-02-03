package Olympiads.L3.USACO;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class LineupQueries {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int Q = Integer.parseInt(reader.readLine());
        for (int i = 0; i < Q; i++) {
            StringTokenizer t = new StringTokenizer(reader.readLine());
            long a = Long.parseLong(t.nextToken()), b = Long.parseLong(t.nextToken()), c =
                    Long.parseLong(t.nextToken());

            if (a == 1) {
                if (c <= 1 && b == 0) { System.out.println(0); continue; }
                if (c < 2*b) { System.out.println(b); continue;}
                if (c < 3*b) { System.out.println(b - (c - (2 * b - 1))); continue; }
                long start = 3 * b;
                long nextInc = start / 2 + 1;
                if (start == 0) { start = 1; }
                while (start + nextInc <= c && start + nextInc >= 0) {
                    start += nextInc;
                    nextInc = start / 2 + 1;
                }
                System.out.println(start / 2 - (c - start));
            } else {
                if (b > c / 2) { System.out.println(b); continue; }
                long ans = (c - 2 * b) / 3;
                long next = (c - 2 * b) % 3 == 2 ? ans + 1 : ans;
                long pos = b + next;
                long curr = c - next;
                while ((curr % 2 == 0 || pos != curr / 2 + 1) && curr > 0) {
                    curr--;
                    ans = curr / 3;
                    next = curr % 3 == 2 ? ans + 1 : ans;
                    pos = next;
                    curr -= next;
                }
                if (curr != 0) System.out.println((curr + 1) / 2);
                else System.out.println(0);
            }
        }
    }
}
