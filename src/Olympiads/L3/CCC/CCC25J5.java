package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.PriorityQueue;

record Pair25J5 (int a, int b) {}
record Triple25J5 (int a, int b, int c) {}

public class CCC25J5 {
    static int M;
    static int R;
    static int C;

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        R = Integer.parseInt(reader.readLine());
        C = Integer.parseInt(reader.readLine());
        M = Integer.parseInt(reader.readLine());

        int[] one = new int[C];
        int[] two = new int[C];

        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                int first = j > 0 ? one[j - 1] : Integer.MAX_VALUE;
                int second = j < C - 1 ? one[j + 1] : Integer.MAX_VALUE;
                int third = one[j];
                two[j] = getTile(j, i) + Math.min(first, Math.min(second, third));
            }
            one = two.clone();
        }
        System.out.println(Arrays.stream(two).min().orElse(0));
    }

    static int getTile(int x, int y) {
        int val = (y*C%M+(x+1))%M;
        return y == R ? 0 : (val == 0 ? M : val);
    }
}
