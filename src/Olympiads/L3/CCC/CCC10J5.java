package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

record node(int x, int y) {
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}

public class CCC10J5 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer a = new StringTokenizer(reader.readLine());
        StringTokenizer b = new StringTokenizer(reader.readLine());
        int ax = Integer.parseInt(a.nextToken());
        int ay = Integer.parseInt(a.nextToken());
        int bx = Integer.parseInt(b.nextToken());
        int by = Integer.parseInt(b.nextToken());

        int[][] grid = new int[8][8];

        Queue<node> q = new ArrayDeque<>();
        q.add(new node(ax, ay));

        int[][] pos = {
                {2 , 1},
                {2, -1},
                {1, 2},
                {1, -2},
                {-1, 2},
                {-1, -2},
                {-2, 1},
                {-2, -1}
        };

        HashSet<node> visited = new HashSet<>();

        while (!q.isEmpty()) {
            node next = q.poll();
            int x = next.x();
            int y = next.y();

            if (x == bx && y == by) {
                System.out.println(grid[y - 1][x - 1]);
            } else {
                for(int[] i : pos) {
                    int new_x  = x + i[0];
                    int new_y = y + i[1];
                    node newNode = new node(new_x, new_y);

                    if (!visited.contains(newNode) &&
                        new_x > 0 &&
                            new_x <= 8 &&
                            new_y > 0 &&
                            new_y <= 8
                    ) {
                        visited.add(newNode);
                        grid[new_y - 1][new_x - 1] = grid[y - 1][x - 1] + 1;
                        q.add(newNode);
                    }
                }
            }
        }
    }
}
