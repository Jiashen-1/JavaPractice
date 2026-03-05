package Olympiads.L3.DMOPC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;
//https://dmoj.ca/problem/dmopc14c3p6


public class NotEnoughTime {
    public static void main(String[] args) throws Exception {
        get();
        int N = g(), T = g();
        int[] prev = new int[T + 1];
        int[] dp = new int[T + 1];
        for (int i = 0; i < N; i++) {
            get();
            int Pp = g(), Vp = g(), Pa = g(), Va = g(), Pg = g(), Vg = g();
            int[][] choices = {
                    {Pp, Vp},
                    {Pa, Va},
                    {Pg, Vg}
            };

            for(int[] choice : choices) {
                for (int j = choice[0]; j <= T; j++) {
                    dp[j] = Math.max(dp[j], prev[j - choice[0]] + choice[1]);
                }
            }

            prev = dp.clone();
        }

        System.out.println(dp[T]);
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
    static int p() throws Exception { return Integer.parseInt(reader.readLine()); }
}