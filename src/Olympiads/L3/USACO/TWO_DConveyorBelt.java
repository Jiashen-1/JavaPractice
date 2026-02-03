package Olympiads.L3.USACO;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class TWO_DConveyorBelt {
    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static int N, Q, count;
    static int[][] pos = {
            {0, 1},
            {0, -1},
            {1, 0},
            {-1, 0}
    };
    static HashMap<String, int[]> nextOne;
    static StringTokenizer t;
    static String[][] grid;
    static boolean[][] goes;
    static Queue<int[]> q = new ArrayDeque<>();

    static int g() { return Integer.parseInt(t.nextToken()); }

    static void bfs() {
        while (!q.isEmpty()) {
            int[] next = q.poll();
            for(int[] position : pos) {
                int nX = next[0] + position[0], nY = next[1] + position[1];
                if (nX >= 0 && nX < N && nY > 0 && nY < N && !goes[nY][nX]) {
                    if (!grid[nY][nX].equals("?")) {
                        int[] dir = nextOne.get(grid[nY][nX]);
                        int nnX = nX + dir[0], nnY = nY + dir[1];
                        if (nnX != next[0] || nnY != next[1]) continue;
                    }

                    goes[nY][nX] = true;
                    q.add(new int[]{nX, nY});
                }
            }
        }
    }

    public static void main(String[] args) throws Exception {
        t = new StringTokenizer(reader.readLine());
        N = g(); Q = g();
        grid = new String[N][N]; goes = new boolean[N][N];
        Stack<int[]> stack = new Stack<>();
        nextOne.put("R", new int[]{1,0});
        nextOne.put("L", new int[]{-1, 0});
        nextOne.put("U", new int[]{0, -1});
        nextOne.put("D", new int[]{0, 1});

        for (int i = 0; i < Q; i++) {
            t = new StringTokenizer(reader.readLine());
            int a = g() - 1, b = g() - 1;
            String c = t.nextToken();
            grid[a][b] = c;
            stack.push(new int[]{b, a});
        }

        for (int i = 0; i < N; i++) {
            if (grid[0][i].equals("U")) { goes[0][i] = true; q.add(new int[]{i, 0}); }
            if (grid[N - 1][i].equals("D")) { goes[N - 1][i] = true; q.add(new int[]{i, N - 1}); }
            if (grid[i][0].equals("L")) { goes[i][0] = true; q.add(new int[]{0, i}); }
            if (grid[i][N - 1].equals("R")) { goes[i][N - 1] = true; q.add(new int[]{N - 1, i}); }
        }

        bfs();
    }
}
