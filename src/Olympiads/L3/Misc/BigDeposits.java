package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BigDeposits {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int P = Integer.parseInt(t.nextToken());
        int Y = Integer.parseInt(t.nextToken());
        long T = Long.parseLong(t.nextToken());

        long left = 1;
        long right = T;

        while (left < right) {
            long mid = (left + right) / 2;

            long count = 0;
            for (int i = 0; i < Y; i++) {
                count += mid;
                count = count * (100 + P) / 100;
                if (count >= T || count < 0) {
                    count = -1;
                    break;
                }
            }

            if (count >= 0) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        System.out.println(left);
    }
}
