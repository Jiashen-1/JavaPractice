package Olympiads.L3.USACO;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.StringTokenizer;

public class FarmerJohnActuallyFarms {
    static void testCase(BufferedReader reader) throws Exception {
        int N = Integer.parseInt(reader.readLine());
        int[] heights = new int[N];
        int[] inches = new int[N];
        int[] t = new int[N];
        ArrayList<Integer> f = new ArrayList<>();
        StringTokenizer s1 = new StringTokenizer(reader.readLine());
        StringTokenizer s2 = new StringTokenizer(reader.readLine());
        StringTokenizer s3 = new StringTokenizer(reader.readLine());
        for (int i = 0; i < N; i++) {
            heights[i] = Integer.parseInt(s1.nextToken());
            inches[i] = Integer.parseInt(s2.nextToken());
            t[i] = Integer.parseInt(s3.nextToken());
            f.add(i);
        }

        f.sort(Comparator.comparingInt(a -> t[a]));
        long max = Long.MAX_VALUE;
        long min = 0;

        for (int i = N - 1; i >= 1; i--) {
            int i_1 = f.get(i - 1);
            int i_2 = f.get(i);
            long coN = inches[i_1] - inches[i_2];
            long coC = heights[i_2] - heights[i_1];
            if (coN == 0) {
                if (coC >= 0) {
                    max = Long.MIN_VALUE;
                }
                continue;
            }

            if (coN > 0) {
                min = Math.max(min, Math.floorDiv(coC, coN) + 1);
            } else {
                max = Math.min(max, Math.floorDiv(coC, coN) - (coC % (-coN) == 0 ? 1 : 0));
            }
        }

        if (max >= min) { System.out.println(min); }
        else { System.out.println(-1); }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(reader.readLine());
        for (int i = 0; i < T; i++) { testCase(reader); }
    }
}
