import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        get();
        int N = g();
        int[] arr1 = new int[N];
        for(int i = 0; i < N; i++) arr1[i] = g();
        get();
        int M = g();
        int[] arr2 = new int[M];
        for(int i = 0; i < M; i++) arr2[i] = g();

        int[][] dp = new int[N + 1][M + 1];
        int firstArr = 1, secondArr = 1;
        for(int i = 1; i <= M; i++) {
            if (secondArr % 2 == arr2[i - 1]) {
                dp[0][i] = secondArr;
                secondArr++;
            } else {
                secondArr++;
                dp[0][i] = secondArr;
                secondArr++;
            }
        }
        for(int i = 1; i <= N; i++) {
            if (firstArr % 2 == arr1[i - 1]) {
                dp[i][0] = firstArr;
                firstArr++;
            } else {
                firstArr++;
                dp[i][0] = firstArr;
                firstArr++;
            }
        }

        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= M; j++) {
                if (arr1[i - 1] != arr2[j - 1]) {
                    dp[i][j] = dp[i - 1][j - 1] + 2;
                } else {
                    dp[i][j] = Math.min(dp[i - 1][j], dp[i][j - 1]) + 2;
                }
            }
        }

        System.out.println(dp[N][M]);
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
    static int p() throws Exception { return Integer.parseInt(reader.readLine()); }
    static long gL() { return Long.parseLong(t.nextToken()); }
    static long pL() throws Exception { return Long.parseLong(reader.readLine()); }
}