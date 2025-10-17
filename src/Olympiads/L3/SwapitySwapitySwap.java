package Olympiads.L3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class SwapitySwapitySwap {
    public static void main(String[] args) throws Exception{
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int n = Integer.parseInt(t.nextToken());
        int m = Integer.parseInt(t.nextToken());
        int k = Integer.parseInt(t.nextToken());
        int[][] flips = new int[m][2];
        for (int i = 0; i < m; i++) {
            StringTokenizer ab = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(ab.nextToken());
            int b = Integer.parseInt(ab.nextToken());
            flips[i][0] = a - 1;
            flips[i][1] = b - 1;
        }

        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            int position = i;

            int repeat = 0;
            ArrayList<Integer> d = new ArrayList<>();
            d.add(i);
            do {
                for (int j = 0; j < m; j++) {
                    int start = flips[j][0];
                    int end = flips[j][1];

                    if (position >= start && position <= end) {
                        position = end - (position - start);
                        d.add(position);
                    }
                }
                repeat++;
            } while (position != i);

            //System.out.println(repeat);
            int msLeft = k % repeat;
            nums[d.get(msLeft != 0 ? msLeft * m - 1 : 0)] = i;
        }

        for(int i : nums) System.out.println(i + 1);
    }
}
