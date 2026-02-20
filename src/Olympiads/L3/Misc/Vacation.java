package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

//https://dmoj.ca/problem/dpc

public class Vacation {
    static int N;
    static int[][] dp;

    public static void main(String[] args) throws Exception {
        N = Integer.parseInt(reader.readLine());
        dp = new int[N][3];
        int[][] data = new int[N][3];
        for (int i = 0; i < N; i++) {
            get();
            data[i][0] = g();
            data[i][1] = g();
            data[i][2] = g();
        }

        dp[N - 1][0] = data[N - 1][0];
        dp[N - 1][1] = data[N - 1][1];
        dp[N - 1][2] = data[N - 1][2];

        for (int i = N - 2; i >= 0; i--) {
            for (int j = 0; j < 3; j++)
                dp[i][j] = data[i][j] + Math.max(dp[i + 1][(j + 1) % 3], dp[i + 1][(j + 2) % 3]);
        }
        System.out.println(Arrays.stream(dp[0]).max().orElse(-1));
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
}
