package Olympiads.L3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class CCC23S2 {
    public static void main(String[] args)throws Exception {
        BufferedReader r = new BufferedReader(new InputStreamReader(System.in));
        int n = p(r.readLine());
        int[] ints = new int[n];
        StringTokenizer a = new StringTokenizer(r.readLine());
        for (int i = 0; i < n; i++) {
            ints[i] = p(a.nextToken());
        }

        StringBuilder builder = new StringBuilder();

        for (int length = 1; length < n + 1; length++) {
            int min = Integer.MAX_VALUE;

            for (int i = 0; i < n - length + 1; i++) {
                int s = 0;
                int end = length % 2 == 0 ? i + length / 2 : i + length / 2 + 1;
                for (int j = i; j < end; j++) {
                    int diff = Math.abs(ints[j] - ints[i + length - 1 - (j - i)]);
                    s += diff;
                }
                min = Math.min(s, min);
            }

            builder.append(" ").append(min);
        }

        System.out.println(builder.toString().strip());
    }

    static int p(String a) {
        return Integer.parseInt(a);
    }
}
