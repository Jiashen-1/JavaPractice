package Olympiads.L3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class CCC22S3 {
    static int m;
    static long startNext = 1;

    static int dNext(int next) {
        if (next + 1 > m) {
            return 1;
        } else {
            return next + 1;
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer nmk = new StringTokenizer(reader.readLine());
        int n = Integer.parseInt(nmk.nextToken());
        m = Integer.parseInt(nmk.nextToken());
        long k = Long.parseLong(nmk.nextToken());

        if (k < n) {
            System.out.println(-1);
            return;
        }

        if (m == 1) {
            System.out.println(k == n ? "1 ".repeat(n).strip() : -1);
            return;
        }

        long sum = 0;
        int prev = 1;
        int next = 1;
        long subStart = 0;
        long[] b = new long[(int) n];
        for (int i = 0; i < n; i++) {
            if (sum == k) {
                b[i] = prev;
                continue;
            }

            if (i - subStart == m) {
                subStart++;
            }

            long s = i - subStart + 1;

            if (sum + s > k) {
                long diff = k - sum;
                b[i] = b[Math.toIntExact(i - diff)];
                subStart = i;
                sum = k;
            } else {
                b[i] = next;
                prev = next;
                sum += s;
                next = dNext(next);
            }
        }

        if (sum == k) {
            for (int i = 0; i < n; i++) {
                System.out.print(b[i] + " ");
            }
        } else {
            System.out.println(-1);
        }

    }
}
