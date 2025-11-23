package Olympiads.L3.CCC;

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
        int[] prevOdd = new int[n];
        int[] prevEven = ints.clone();

        for (int length = 1; length < n + 1; length++) {
            int min = Integer.MAX_VALUE;

            if (length == 2) {
                for (int i = 0; i < n - 1; i++) {
                    int num = Math.abs(ints[i] - ints[i + 1]);
                    min = Math.min(min, num);
                    prevEven[i] = num;
                }
            } else if (length == 1) {
                min = 0;
            } else {
                int right = length - 1;
                int left = 0;

                if (length % 2 == 1) {
                    while (right < n) {
                        int sum = Math.abs(ints[left] - ints[right]) + prevOdd[left + 1];
                        min = Math.min(sum, min);
                        prevOdd[left] = sum;
                        right++;
                        left++;
                    }
                } else {
                    while (right < n) {
                        int sum = Math.abs(ints[left] - ints[right]) + prevEven[left + 1];
                        min = Math.min(sum, min);
                        prevEven[left] = sum;
                        right++;
                        left++;
                    }
                }
            }

            builder.append(" ").append(min);
        }

        System.out.println(builder.toString().strip());
    }

    static int p(String a) {
        return Integer.parseInt(a);
    }
}
