package Olympiads.L3.DMOPC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

record Pair(int a, int b){}

public class DMOPC13Contest1P4AFK {
    static int[][] nextPositions = {
            {1, 0},
            {-1, 0},
            {0, 1},
            {0, -1}
    };

    static boolean works(int i, int j, int boundsI, int boundsJ) {
        return i >= 0 && j >= 0 && i < boundsI && j < boundsJ;
    }

    static int dis(String[] grid, Pair start, Pair end) {
        int iBound = grid.length;
        int jBound = grid[0].length();
        int[][] distances = new int[iBound][jBound];
        boolean[][] visited = new boolean[iBound][jBound];
        boolean found = false;
        Queue<Pair> q = new ArrayDeque<>();
        q.add(start);

        while (!q.isEmpty() && !found) {
            Pair next = q.poll();

            for (int[] i : nextPositions) {
                int nextX = next.a() + i[0];
                int nextY = next.b() + i[1];

                if (works(nextY, nextX, iBound, jBound) && (grid[nextY].charAt(nextX) == 'W' || grid[nextY].charAt(nextX) == 'O')) {
                    if (!visited[nextY][nextX]) {
                        Pair p = new Pair(nextX, nextY);
                        visited[nextY][nextX] = true;
                        distances[nextY][nextX] = distances[next.b()][next.a()] + 1;
                        q.add(p);

                        if (p.equals(end)) {
                            found = true;
                            break;
                        }
                    }
                }
            }
        }

        return found ? distances[end.b()][end.a()] : 10000;
    }

    public static void main(String[] args) throws Exception{
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int cases = Integer.parseInt(reader.readLine());

        for (int i = 0; i < cases; i++) {
            StringTokenizer ab = new StringTokenizer(reader.readLine());
            int l = Integer.parseInt(ab.nextToken());
            int w = Integer.parseInt(ab.nextToken());

            String[] grid = new String[w];
            Pair start = null;
            Pair end = null;

            for (int j = 0; j < w; j++) {
                String t = reader.readLine();
                grid[j] = t;

                for (int k = 0; k < l && (start == null || end == null); k++) {
                    if (t.charAt(k) == 'W') {
                        end = new Pair(k, j);
                    } else if (t.charAt(k) == 'C') {
                        start = new Pair(k, j);
                    }
                }
            }

            int range = dis(grid, start, end);

            if (range < 60) {
                System.out.println(range);
            } else {
                System.out.println("#notworth");
            }
        }
    }
}
