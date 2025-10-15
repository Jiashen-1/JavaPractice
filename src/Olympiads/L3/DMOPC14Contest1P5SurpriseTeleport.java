package Olympiads.L3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.StringTokenizer;

record Pair(int a, int b) {}

public class DMOPC14Contest1P5SurpriseTeleport {
    static BufferedReader r = new BufferedReader(new InputStreamReader(System.in));
    static int read() throws Exception {
        return Integer.parseInt(r.readLine());
    }
    static int t (StringTokenizer a) {
        return Integer.parseInt(a.nextToken());
    }

    static int[][] positions = {
            {0, 1},
            {0, -1},
            {-1, 0},
            {1, 0}
    };

    public static void main(String[] args) throws Exception{
        StringTokenizer a = new StringTokenizer(r.readLine());
        int rows = t(a);
        int columns = t(a);
        a = new StringTokenizer(r.readLine());
        int starty = t(a);
        int startx = t(a);
        a = new StringTokenizer(r.readLine());
        int endy = t(a);
        int endx = t(a);
        Pair start = new Pair(startx, starty);
        String[] grid = new String[rows];

        for (int i = 0; i < rows; i++) {
            grid[i] = r.readLine();
        }

        HashSet<Pair> tps = new HashSet<>();

        int tp = read();
        for (int i = 0; i < tp; i++) {
            a = new StringTokenizer(r.readLine());
            int y = t(a);
            int x = t(a);

            tps.add(new Pair(x, y));
        }

        //find length without tp
        Queue<Pair> q = new ArrayDeque<>();
        boolean[][] visited = new boolean[rows][columns];
        int[][] distance = new int[rows][columns];

        q.add(start);
        visited[starty][startx] = true;

        o:
        while (!q.isEmpty()) {
            Pair next = q.poll();

            for(int[] c : positions) {
                int nextx = next.a() + c[0];
                int nexty = next.b() + c[1];

                if (nextx >= 0 && nexty >= 0 && nextx < columns && nexty < rows && !visited[nexty][nextx] && grid[nexty].charAt(nextx) == 'O') {
                    visited[nexty][nextx] = true;
                    distance[nexty][nextx] = distance[next.b()][next.a()] + 1;
                    q.add(new Pair(nextx, nexty));

                    if (nextx == endx && nexty == endy) {
                        break o;
                    }
                }
            }
        }

        // find length with tp
        q = new ArrayDeque<>();
        visited = new boolean[rows][columns];
        int[][] distance2 = new int[rows][columns];
        q.add(start);
        visited[starty][startx] = true;
        int d = -1;

        if (!tps.contains(start)) {
            nloop:
            while (!q.isEmpty()) {
                Pair next = q.poll();

                for (int[] c : positions) {
                    int nextx = next.a() + c[0];
                    int nexty = next.b() + c[1];

                    if (nextx >= 0 && nexty >= 0 && nextx < columns && nexty < rows && !visited[nexty][nextx] && grid[nexty].charAt(nextx) == 'O') {
                        visited[nexty][nextx] = true;
                        distance2[nexty][nextx] = distance2[next.b()][next.a()] + 1;
                        Pair pa = new Pair(nextx, nexty);
                        q.add(pa);

                        if (tps.contains(pa)) {
                            d = distance2[nexty][nextx];
                            break nloop;
                        }
                    }
                }
            }

            System.out.println(distance[endy][endx] - d);
        } else {
            System.out.println(distance[endy][endx]);
        }
    }
}
