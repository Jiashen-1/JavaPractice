package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class SplittingASequence {
    static int[] numbers;
    static int M;

    static int construct(long tSum) {
        long count = 0;
        int s = 1;
        for(int i : numbers) {
            count += i;
            if (count > tSum) {
                s++;
                count = i;
            }
        }

        return s;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int N = Integer.parseInt(t.nextToken());
        M = Integer.parseInt(t.nextToken());
        numbers = Arrays.stream(reader.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

        long left = Arrays.stream(numbers).max().orElse(0);
        long right = Arrays.stream(numbers).sum();

        while (left < right) {
            long mid = (left + right) / 2;
            int result = construct(mid);
            if (result > M) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        System.out.println(left);
    }
}
