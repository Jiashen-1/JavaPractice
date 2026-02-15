package Olympiads.L3.Misc;

import java.io.*;
import java.util.*;

public class Knapsack1 {
    static long[][] dp;
    static int[][] items;
    static int N, W;

    public static void main(String[] args) throws Exception {
        get();
        N = g(); W = g();
        dp = new long[N + 1][W + 1];
        items = new int[N][2];

        for (int i = 0; i < N; i++) {
            get();
            items[i][0] = g();
            items[i][1] = g();
            //weight, value
        }

        for (int i = 0; i <= N; i++) {
            for (int j = 0; j <= W; j++) {
                if (i == 0 || j == 0) {
                    dp[i][j] = 0;
                } else if (items[i - 1][0] > j) {
                    dp[i][j] = dp[i - 1][j];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i - 1][j - items[i - 1][0]] + items[i - 1][1]);
                }
            }
        }

        System.out.println(dp[N][W]);
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
}
