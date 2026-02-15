package Olympiads.L3.Misc;
//https://dmoj.ca/problem/dpa

import java.util.*;
import java.io.*;

public class Frog1 {
    static int N;
    static int[] dp, stones;

    public static int calculate(int pos) {
        if (dp[pos] != Integer.MAX_VALUE) return dp[pos];
        if (pos != N - 2) {
            dp[pos] = Math.min(Math.abs(stones[pos] - stones[pos + 1]) + calculate(pos + 1),
                    Math.abs(stones[pos] - stones[pos + 2]) + calculate(pos + 2));
        } else {
            dp[pos] = Math.abs(stones[pos] - stones[pos + 1]) + calculate(pos + 1);
        }

        return dp[pos];
    }

    public static void main(String[] args) throws Exception{
        get();
        N = g();
        stones = new int[N]; dp = new int[N];
        Arrays.fill(dp, Integer.MAX_VALUE);
        get();
        for (int i = 0; i < N; i++) {
            stones[i] = g();
        }
        dp[N - 1] = 0;
        System.out.println(calculate(0));
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
}
