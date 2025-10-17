package Olympiads.L3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class CCC22S3 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer nmk = new StringTokenizer(reader.readLine());
        long n = Long.parseLong(nmk.nextToken());
        long m = Long.parseLong(nmk.nextToken());
        long k = Long.parseLong(nmk.nextToken());

        if (k < n || k > 2 * n - 1) {
            System.out.println(-1);
            return;
        }

        long sum = n;
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0 && sum < k) {
                b.append("1 ");
            } else if (sum < k) {
                sum += 2;
                b.append("2 ");
            } else if (sum > k) {
                b.append("2 ");
            } else {
                b.append("1 ");
            }
        }

        System.out.println(b.toString().strip());
    }
}
