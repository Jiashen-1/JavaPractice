package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class GettingGoodAtProgramming {
    public static void main(String[] args) throws Exception {
        get();
        int N = g(), T = g();
        int[][][] items = new int[N][100][2];
        int[][] dp = new int[N + 1][T + 1];

        for (int i = 0; i < N; i++) {
            get();
            int L = g();
            int timeElapsed = 0;
            int valueElapsed = 0;

            for (int j = 0; j < L; j++) {
                int time = g(), value = g();
                timeElapsed += time; valueElapsed += value;
                items[i][j][0] = timeElapsed; items[i][j][1] = valueElapsed;
            }
        }

        for (int i = 0; i < N; i++) {
            for(int[] choice : items[i]) {
                int time = choice[0], value = choice[1];
                for (int j = time; j <= T; j++)
                    dp[i + 1][j] = Math.max(dp[i + 1][j], Math.max(dp[i][j], dp[i][j - time] + value));
            }
        }

        System.out.println(dp[N][T]);
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
    static int p() throws Exception { return Integer.parseInt(reader.readLine()); }
}
