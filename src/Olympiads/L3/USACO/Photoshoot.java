package Olympiads.L3.USACO;

import java.io.*;
import java.util.*;

public class Photoshoot {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int N = Integer.parseInt(t.nextToken()), K = Integer.parseInt(t.nextToken());
        int Q = Integer.parseInt(reader.readLine());
        int[][] grid = new int[N + 1][N + 1];
        int[][] beauty = new int[N + 1][N + 1];
        long p = 0;
        for (int i = 0; i < Q; i++) {
            StringTokenizer t1 = new StringTokenizer(reader.readLine());
            int r = Integer.parseInt(t1.nextToken()), c = Integer.parseInt(t1.nextToken()), v =
                    Integer.parseInt(t1.nextToken());
            int change = v - beauty[r][c];
            beauty[r][c] = v;
            for (int j = Math.max(r - K + 1, 1); j <= Math.min(r, N - K + 1); j++) {
                for (int l = Math.max(c - K + 1, 1); l <= Math.min(c, N - K + 1); l++) {
                    grid[j][l] += change;
                    p = Math.max(p, grid[j][l]);
                }
            }
            System.out.println(p);
        }
    }
}