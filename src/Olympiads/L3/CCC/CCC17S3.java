package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class CCC17S3 {
    public static void main(String[] args) throws Exception {
        int N = Integer.parseInt(reader.readLine());
        int[] wood = new int[4001];
        get();
        for (int i = 0; i < N; i++) {
            wood[g()]++;
        }

        int max = -1;
        int maxCnt = 0;

        for (int i = 2; i <= 4000; i++) {
            int cnt = 0;
            for (int j = 1; j <= i / 2; j++) {
                int needed = i - j;
                if (needed != j) cnt += Math.min(wood[needed], wood[j]);
                else cnt += wood[j] / 2;
            }

            if (cnt > max) {
                max = cnt;
                maxCnt = 1;
            } else if (cnt == max) {
                maxCnt++;
            }
        }

        System.out.println(max + " " + maxCnt);
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
}
