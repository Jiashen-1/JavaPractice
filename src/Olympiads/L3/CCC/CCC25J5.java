package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Comparator;
import java.util.PriorityQueue;

public class CCC25J5 {
    static int M;
    static int R;
    static int C;

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        R = Integer.parseInt(reader.readLine());
        C = Integer.parseInt(reader.readLine());
        M = Integer.parseInt(reader.readLine());

        int[][] dis = new int[R + 1][C];
        PriorityQueue<int[]> q = new PriorityQueue<>(Comparator.comparingInt(a -> a[2]));
        for(int i = 0; i < C; i++) { int t = getTile(i, 0); q.add(new int[]{i, 0, t}); dis[0][i] = t; }
        while (!q.isEmpty()) {
            int[] next = q.poll();

            if (next[2] <= dis[next[1]][next[0]]) {

            }
        }
    }

    static int getTile(int x, int y) {
        return y == R ? 0 : (y*C%M+(x+1))%M;
    }
}
