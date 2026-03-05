package Olympiads.L3.DMOPC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class ARomanticDinner {
    public static void main(String[] args) throws Exception {
        get();
        int M = g(), U = g(), R = g();
        int[][] dp = new int[M + 1][U + 1]; // max value at weight w with u units eaten for item i

        int[][] items = new int[R][3];

        for (int i = 0; i < R; i++) {
            get();
            items[i][0] = g();
            items[i][1] = g();
            items[i][2] = g();
            // value, weight, food
        }

        for (int i = 0; i < R; i++) {
            int[] item = items[i];
            int value = item[0], weight = item[1], food = item[2];
            for (int j = M; j >= weight; j--) {
                for (int k = U; k >= food; k--) {
                    dp[j][k] = Math.max(dp[j][k], dp[j - weight][k - food] + value);
                }
            }
        }

        System.out.println(dp[M][U]);
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
    static int p() throws Exception { return Integer.parseInt(reader.readLine()); }
}