package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Knapsack3 {
    public static void main(String[] args) throws Exception {
        get();
        int N = g(), M = g();
        long[] dp = new long[5001];
        for (int i = 0; i < N; i++) {
            get();
            long n = g(), v = g(), p = g();
            long nextPower = 1;

            while (n != 0) {
                long weight;
                long value;

                if (n >= nextPower) {
                    weight = nextPower * v;
                    value = nextPower * p;
                    n -= nextPower;
                    nextPower <<= 1;
                } else {
                    weight = n * v;
                    value = n * p;
                    n = 0;
                }

                for (int j = 5000; j >= weight; j--)
                    dp[j] = Math.max(dp[j], dp[(int) (j - weight)] + value);
            }
        }

        long max = Long.MIN_VALUE;
        for (int i = 0; i < M; i++) {
            get();
            int c = g(), f = g();
            max = Math.max(dp[c] - f, max);
        }

        System.out.println(max);
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
    static int p() throws Exception { return Integer.parseInt(reader.readLine()); }
}
