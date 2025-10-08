package Olympiads.L3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class CCC23S3 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int N = Integer.parseInt(t.nextToken());
        int M = Integer.parseInt(t.nextToken());
        int R = Integer.parseInt(t.nextToken());
        int C = Integer.parseInt(t.nextToken());

        char[][] grid = new char[N][M];

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (j < C || i < R) {
                    grid[i][j] = 'a';
                } else {
                    grid[i][j] = 'b';
                }
            }
        }

        for (int i = 0; i < N; i++) {
            
        }

        System.out.println(Arrays.deepToString(grid));
    }
}
