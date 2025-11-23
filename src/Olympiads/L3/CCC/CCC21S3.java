package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class CCC21S3 {
    static int[][] pwd;
    public static long getTime(long mid) {
        long t = 0;
        for(int[] i : pwd) {
            int p = i[0], w = i[1], d = i[2];
            t += ((Math.max(0, Math.abs(p - mid) - d)) * w);
        }

        return t;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(reader.readLine());

        long left = 0;
        long right = 1000000000;

        pwd = new int[N][3];

        for (int i = 0; i < N; i++) {
            StringTokenizer t = new StringTokenizer(reader.readLine());
            int p = Integer.parseInt(t.nextToken());
            int w = Integer.parseInt(t.nextToken());
            int d = Integer.parseInt(t.nextToken());
            pwd[i][0] = p;
            pwd[i][1] = w;
            pwd[i][2] = d;
        }

        long min = Long.MAX_VALUE;

        while (left < right) {
            long mid = (left + right) / 2;

            long one = getTime(mid);
            long two = getTime( mid + 1);

            min = Math.min(min, Math.min(one, two));

            if (one > two) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        System.out.println(min);
    }
}
