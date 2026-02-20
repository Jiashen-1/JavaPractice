package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
//https://dmoj.ca/problem/dpb

public class Frog2 {
    static int N, K;
    static int[] dp;

    public static void main(String[] args) throws Exception {
        get();
        N = g(); K = g();
        dp = new int[N];
        int[] data = new int[N];
        get();
        for (int i = 0; i < N; i++) {
            data[i] = g();
        }

        for (int i = N - 2; i >= 0; i--) {
            int min = Integer.MAX_VALUE;
            for (int j = i + 1; j <= i + K && j < N; j++) {
                min = Math.min(min, Math.abs(data[i] - data[j]) + dp[j]);
            }
            dp[i] = min;
        }

        System.out.println(dp[0]);
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
}
