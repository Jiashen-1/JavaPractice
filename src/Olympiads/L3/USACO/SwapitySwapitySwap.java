package Olympiads.L3.USACO;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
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

        int[][] lift = new int[n][61];

        for (int i = 0; i < n; i++) {
            int position = i;

            for (int j = 0; j < m; j++) {
                int start = flips[j][0];
                int end = flips[j][1];

                if (position >= start && position <= end) {
                    position = end - (position - start);
                }
            }

            lift[i][0] = position;
        }

        for (int i = 1; i < 61; i++) {
            for (int j = 0; j < n; j++) {
                lift[j][i] = lift[lift[j][i - 1]][i - 1];
            }
        }

        int[] finals = new int[n];
        Arrays.fill(finals, -1);

        for (int i = 0; i < n; i++) {
            int r = k;
            int next = i;

            while (r != 0) {
                int jumps = 0;

                for (int j = 0; j < 61; j++) {
                    if ((1 << j) > r) {
                        jumps = j - 1;
                        break;
                    }
                }

                next = lift[next][jumps];
                r -= (1 << jumps);
            }

            finals[next] = i;
        }

        for (int i = 0; i < n; i++) {
            System.out.println(finals[i] == -1 ? i + 1 : finals[i] + 1);
        }
    }
}
