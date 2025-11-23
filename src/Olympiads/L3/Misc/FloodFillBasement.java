package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class FloodFillBasement {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        int[][] positions = {
                {0,1},
                {1,1},
                {0, -1},
                {1, 0},
                {1, -1},
                {-1, 0},
                {-1, -1},
                {-1, 1}
        };

        StringTokenizer t = new StringTokenizer(reader.readLine());
        int x = Integer.parseInt(t.nextToken());
        int y = Integer.parseInt(t.nextToken());
        int x1 = Integer.parseInt(t.nextToken());
        int y1 = Integer.parseInt(t.nextToken());

        Pair start = new Pair(x1 - 1, y - y1);
        String[] grid = new String[y];

        for (int i = 0; i < y; i++) {
            grid[i] = reader.readLine();
        }

        Queue<Pair> q = new ArrayDeque<>();
        q.add(start);
        HashSet<Pair> v = new HashSet<>();
        v.add(start);
        int[][] distances = new int[y][x];

        while (!q.isEmpty()) {
            Pair next = q.poll();

            for (int[] i : positions) {
                int nx = next.a() + i[0];
                int ny = next.b() + i[1];
                Pair n = new Pair(nx, ny);
                if (nx >= 0 && nx < x && ny >= 0 && ny < y && !v.contains(n) && grid[ny].charAt(nx) != '*') {
                    v.add(n);
                    q.add(n);
                    distances[ny][nx] = distances[next.b()][next.a()] + 1;
                }
            }
        }

        int max = 0;

        for (int i = 0; i < y; i++) {
            for (int j = 0; j < x; j++) {
                max = Math.max(max, distances[i][j]);
            }
        }

        System.out.println(max);
    }
}
