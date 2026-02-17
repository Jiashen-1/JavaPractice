package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

//https://dmoj.ca/problem/dp1p1
public class MaximumSum {
    static int N;
    static int[] arrSum;
    static int[] dp;

    static int findMax(int index) {
        if (index >= N) return 0;
        if (dp[index] != -1) return dp[index];
        int max = Math.max(findMax(index + 1), findMax(index + 2) + arrSum[index]);
        dp[index] = max;
        return max;
    }

    public static void main(String[] args) throws Exception {
        N = Integer.parseInt(reader.readLine());
        arrSum = new int[N];
        dp = new int[N];
        for (int i = 0; i < N; i++) {
            arrSum[i] = Integer.parseInt(reader.readLine());
        }
        Arrays.fill(dp, -1);
        dp[N - 1] = arrSum[N - 1];

        System.out.println(findMax(0));
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
}
