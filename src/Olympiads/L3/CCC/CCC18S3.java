package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class CCC18S3 {
    static int N, M;
    static char[][] grid;
    static char[][] gridCopy;
    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

    static int g(StringTokenizer t) { return Integer.parseInt(t.nextToken()); }
    static int rl() throws Exception { return Integer.parseInt(reader.readLine()); }
    static HashMap<Character, int[]> dir = new HashMap<>();

    static void camera(int x, int y) {
        for (int i = x; i < M; i++) {
            char c = gridCopy[y][i];
            if (c == 'W') break;
            if (!dir.containsKey(c)) grid[y][i] = 'W';
        }
        for (int i = x; i >= 0; i--) {
            char c = gridCopy[y][i];
            if (c == 'W') break;
            if (!dir.containsKey(c)) grid[y][i] = 'W';
        }
        for (int i = y; i < N; i++) {
            char c = gridCopy[i][x];
            if (c == 'W') break;
            if (!dir.containsKey(c)) grid[i][x] = 'W';
        }
        for (int i = y; i >= 0; i--) {
            char c = gridCopy[i][x];
            if (c == 'W') break;
            if (!dir.containsKey(c)) grid[i][x] = 'W';
        }
    }

    static int[][] nextPositions = {
            {0, 1},
            {0, -1},
            {1, 0},
            {-1, 0}
    };

    public static void main(String[] args) throws Exception{
        dir.put('L', new int[]{-1, 0});
        dir.put('U', new int[]{0, -1});
        dir.put('D', new int[]{0, 1});
        dir.put('R', new int[]{1, 0});

        StringTokenizer t = new StringTokenizer(reader.readLine());
        N = g(t); M = g(t);
        ArrayList<int[]> dots = new ArrayList<>();
        ArrayList<int[]> cameras = new ArrayList<>();
        int[] start = {0, 0};

        grid = new char[N][M]; gridCopy = new char[N][M];

        for (int i = 0; i < N; i++) {
            String next = reader.readLine();
            for (int j = 0; j < M; j++) {
                char nChar = next.charAt(j);
                grid[i][j] = nChar;
                gridCopy[i][j] = nChar;
                if (nChar == '.') dots.add(new int[]{j, i});
                else if (nChar == 'C') cameras.add(new int[]{j, i});
                else if (nChar == 'S') start = new int[]{j, i};
            }
        }

        for (int[] i : cameras) camera(i[0], i[1]);

        int[][] dis = new int[N][M];
        for(int i = 0; i < N; i++) {Arrays.fill(dis[i], Integer.MAX_VALUE);}
        dis[start[1]][start[0]] = 0;
        Deque<int[]> q = new ArrayDeque<>();
        if(grid[start[1]][start[0]] != 'W') q.add(new int[]{start[0], start[1], 0});

        while (!q.isEmpty()) {
            int[] next = q.pollFirst();
            int x = next[0], y = next[1], currDis = next[2];
            char c = grid[y][x];
            if (currDis > dis[y][x]) continue;

            if (!dir.containsKey(c)) {
                for(int[] pos : nextPositions) {
                    int newX = x + pos[0], newY = y + pos[1];
                    int val = currDis + 1;
                    if (newX >= 0 && newX < M && newY >= 0 && newY < N && grid[newY][newX] != 'W' && val < dis[newY][newX]) {
                        dis[newY][newX] = val;
                        q.addLast(new int[]{newX, newY, val});
                    }
                }
            } else {
                int[] pos = dir.get(c);
                int newX = x + pos[0], newY = y + pos[1];
                if (newX >= 0 && newX < M && newY >= 0 && newY < N && grid[newY][newX] != 'W' && currDis < dis[newY][newX]) {
                    dis[newY][newX] = currDis;
                    q.addFirst(new int[]{newX, newY, currDis});
                }
            }
        }

        for(int[] i : dots) {
            if (dis[i[1]][i[0]] != Integer.MAX_VALUE) {
                System.out.println(dis[i[1]][i[0]]);
            } else System.out.println(-1);
        }
    }
}
