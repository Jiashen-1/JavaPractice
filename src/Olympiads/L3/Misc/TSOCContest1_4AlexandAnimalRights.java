package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

record Pair(int a, int b) {}

public class TSOCContest1_4AlexandAnimalRights {
    static boolean[][] visited;
    static int rows;
    static int columns;
    static String[] grid;
    static int[][] positions = {
            {0,1},
            {0,-1},
            {1,0},
            {-1,0}
    };

    static boolean explore(Pair position) {
        boolean r = false;

        for (int[] i : positions) {
            int nextx = position.a() + i[0];
            int nexty = position.b() + i[1];

            if (nextx >= 0 && nextx < columns && nexty >= 0 && nexty < rows && !visited[nexty][nextx] && grid[nexty].charAt(nextx) != '#') {
                Pair p = new Pair(nextx, nexty);
                visited[nexty][nextx] = true;
                boolean result = explore(p);
                r = result || r;
            }
        }
        return r || grid[position.b()].charAt(position.a()) == 'M';
    }

    public static void main(String[] args) throws Exception{
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer ab = new StringTokenizer(reader.readLine());
        rows = Integer.parseInt(ab.nextToken());
        columns = Integer.parseInt(ab.nextToken());

        visited = new boolean[rows][columns];

        grid = new String[rows];

        for (int i = 0; i < rows; i++) {
            String b = reader.readLine();
            grid[i] = b;
        }

        int count = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                if (!visited[i][j] && grid[i].charAt(j) != '#') {
                    visited[i][j] = true;
                    boolean e = explore(new Pair(j, i));
                    System.out.println();
                    if (e) {
                        count++;
                    }

                }
            }
        }

        System.out.println(count);
    }
}
