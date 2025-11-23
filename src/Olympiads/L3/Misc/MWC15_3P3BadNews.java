package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class MWC15_3P3BadNews {
    static int[][] positions = {
            {0, 1},
            {0, -1},
            {1, 0},
            {1, 1},
            {1, -1},
            {-1, 1},
            {-1, 0},
            {-1, -1}
    };

    static boolean[][] visited;
    static String[][] grid;
    static int n;

    static boolean dfs(int x, int y, String word, int next) {
        if (next == word.length()) return true;
        boolean good = false;

        for (int[] i : positions) {
            int nextX = x + i[0];
            int nextY = y + i[1];

            if (nextX >= 0 && nextX < n && nextY >= 0 && nextY < n && !visited[nextY][nextX] && grid[nextY][nextX].equals(String.valueOf(word.charAt(next)))) {
                visited[nextY][nextX] = true;
                good = dfs(nextX, nextY, word, next + 1) || good;
            }
        }

        return good;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer NQ = new StringTokenizer(reader.readLine());
        n = Integer.parseInt(NQ.nextToken());
        int q = Integer.parseInt(NQ.nextToken());

        visited = new boolean[n][n];
        grid = new String[n][n];
        for(int i = 0; i < n; i++) {grid[i] = reader.readLine().split(" ");}

        for (int i = 0; i < q; i++) {
            String word = reader.readLine();
            boolean works = false;

            o:
            for (int y = 0; y < n; y++) {
                for (int x = 0; x < n; x++) {
                    if (grid[y][x].equals(String.valueOf(word.charAt(0)))) {
                        visited[y][x] = true;
                        works = dfs(x, y, word, 1);
                        if (works) {
                            System.out.println("good puzzle!");
                            break o;
                        }
                    }

                    visited = new boolean[n][n];
                }
            }

            if (!works) System.out.println("bad puzzle!");
        }
    }
}
