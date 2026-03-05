package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class CCC26S3 {
    static long gcd(long a, long b) {
        long max = Math.max(a, b);
        long min = Math.min(a, b);
        max %= min;
        if (max == 0) return min;
        return gcd(max, min);
    }

    public static void main(String[] args) throws Exception {
        int N = Integer.parseInt(reader.readLine());
        get();
        if (N == 2) {
            long a = Long.parseLong(t.nextToken()), b = Long.parseLong(t.nextToken());
            if (gcd(a, b) > 1) {
                System.out.println("YES");
                System.out.println("1 1");
                System.out.println(1);
                System.out.println(2);
            } else System.out.println("NO");
        } else if (N == 3) {
            long a = Long.parseLong(t.nextToken()), b = Long.parseLong(t.nextToken()), c = Long.parseLong(t.nextToken());
            long aPb = a + b;
            long aPc = a + c;
            long bPc = b + c;
            if (gcd(a, b) > 1) {
                System.out.println("YES");
                System.out.println("1 1");
                System.out.println(1);
                System.out.println(2);
            } else if (gcd(a, c) > 1) {
                System.out.println("YES");
                System.out.println("1 1");
                System.out.println(1);
                System.out.println(3);
            } else if (gcd(b, c) > 1) {
                System.out.println("YES");
                System.out.println("1 1");
                System.out.println(2);
                System.out.println(3);
            } else if (gcd(aPb, c) > 1) {
                System.out.println("YES");
                System.out.println("2 1");
                System.out.println("1 2");
                System.out.println(3);
            } else if (gcd(aPc, b) > 1) {
                System.out.println("YES");
                System.out.println("2 1");
                System.out.println("1 3");
                System.out.println(2);
            } else if (gcd(bPc, a) > 1) {
                System.out.println("YES");
                System.out.println("2 1");
                System.out.println("2 3");
                System.out.println(1);
            } else {
                System.out.println("NO");
            }
        } else if (N >= 4) {

            int aE = 0;
            int bE = 0;
            int oldOdd = 0;
            StringBuilder alice = new StringBuilder();
            StringBuilder bob = new StringBuilder();
            boolean last = false;

            for (int i = 1; i <= N; i++) {
                long next = Long.parseLong(t.nextToken());
                if (next == -1) { last = true; break; }
                if (next % 2 == 1 && oldOdd != 0) {
                    if (aE == 0) {
                        aE += 2;
                        alice.append(oldOdd).append(" ").append(i).append(" ");
                    } else {
                        bE += 2;
                        bob.append(oldOdd).append(" ").append(i).append(" ");
                    }
                    oldOdd = 0;
                } else if (next % 2 == 1) oldOdd = i;
                else {
                    if (aE == 0) {
                        aE++;
                        alice.append(i).append(" ");
                    } else {
                        bE++;
                        bob.append(i).append(" ");
                    }
                }
            }

            if (!last) {
                System.out.println("YES");
                System.out.println(aE + " " + bE);
                System.out.println(alice.toString().strip());
                System.out.println(bob.toString().strip());
            } else {
                System.out.println(100);
                int index = 1;
                for (int i = 1; i <= 100; i++) {
                    System.out.println("2 2");
                    System.out.println(index + " " + (index + 1));
                    System.out.println((index + 3) + " " + (index + 4));
                    index += 5;
                }
            }
        }
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
    static int p() throws Exception { return Integer.parseInt(reader.readLine()); }
}
