package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Queue;
import java.util.StringTokenizer;

public class CCC08S3 {
    static BufferedReader r = new BufferedReader(new InputStreamReader(System.in));
    static int read() throws Exception {
        return Integer.parseInt(r.readLine());
    }
    static int t (StringTokenizer a) {
        return Integer.parseInt(a.nextToken());
    }

    static HashMap<Character, int[][]> positions = new HashMap<>();

    public static void main(String[] args) throws Exception {

        positions.put('+', new int[][]{
                {0, 1},
                {0, -1},
                {-1, 0},
                {1, 0}
        });
        positions.put('|', new int[][]{
                {0, 1},
                {0, -1},
        });
        positions.put('-', new int[][]{
                {-1, 0},
                {1, 0}
        });

        int cases = read();
        for (int i = 0; i < cases; i++) {
            int rows = read();
            int columns = read();

            String[] grid = new String[rows];

            for (int j = 0; j < rows; j++) grid[j] = r.readLine();

            boolean[][] visited = new boolean[rows][columns];
            Queue<Pair> q = new ArrayDeque<>();
            int[][] intersections = new int[rows][columns];
            q.add(new Pair(0, 0));
            visited[0][0] = true;

            intersections[0][0]++;
            boolean found = rows == 1 && columns == 1;

            outer:
            while (!q.isEmpty()) {
               Pair next = q.poll();

                for (int[] pos: positions.get(grid[next.b()].charAt(next.a()))) {
                    int nx = next.a()+pos[0];
                    int ny = next.b()+pos[1];
                    Pair nou = new Pair(nx, ny);

                    if (nx >= 0 && nx < columns && ny >= 0 && ny < rows && !visited[ny][nx] && grid[ny].charAt(nx) != '*') {
                        visited[ny][nx] = true;
                        intersections[ny][nx] = intersections[next.b()][next.a()] + 1;
                        q.add(nou);

                        if (nx == columns - 1 && ny == rows - 1) {
                            found = true;
                            break outer;
                        }
                    }
                }
            }

            System.out.println(found ? intersections[rows - 1][columns - 1] : -1);
        }
    }
}
