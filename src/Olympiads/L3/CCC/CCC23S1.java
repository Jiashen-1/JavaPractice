package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class CCC23S1 {
    static int[][] r;

    static int getpoints(int y, int x) {
        int total = 3;

        if (x % 2 == 0 && y == 1) {
            if (r[0][x] == 1) total--;
        } else if (x % 2 == 0) {
            if (r[1][x] == 1) total--;
        }

        if (x < r[0].length - 1) {
            if (r[y][x + 1] == 1) total--;
        }

        if (x > 0) {
            if (r[y][x - 1] == 1) total--;
        }

        return total;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine());
        r = new int[2][n];
        StringTokenizer one = new StringTokenizer(reader.readLine());
        StringTokenizer two = new StringTokenizer(reader.readLine());
        for (int i = 0; i < n; i++) {
            int a = Integer.parseInt(one.nextToken());
            int b = Integer.parseInt(two.nextToken());

            r[0][i] = a;
            r[1][i] = b;
        }
        int t = 0;

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < n; j++) {
                if (r[i][j] == 1) {
                    t += getpoints(i, j);
                }
            }
        }

        System.out.println(t);
    }
}
