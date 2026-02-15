package Olympiads.L3.CCC;

import java.io.*;
import java.util.*;

public class CCC18S4 {
    static HashMap<Integer, Long> amounts = new HashMap<>();

    static long calculate(int n) {
        if (amounts.containsKey(n)) return amounts.get(n);
        int prev = -1;
        long count = 0;
        for (int i = n; i >= 2; i--) {
            int amount = n / i;
            if (amount != prev) {
                int to = (n / (amount + 1)) + 1;
                count += (i - to + 1) * calculate(amount);
                i = to;
                prev = amount;
            }
        }

        amounts.put(n, count);
        return count;
    }

    public static void main(String[] args) throws Exception {
        int N = Integer.parseInt(reader.readLine());
        amounts.put(1, 1L);
        System.out.println(calculate(N));
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
}
