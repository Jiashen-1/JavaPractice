package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

record point(int i, int j) {}

public class CCC03S3 {
    static String[] grid;
    static int[][] possible = {{1, 0}, {0, 1}, {0, -1}, {-1, 0}};
    static int rows;
    static int columns;
    static HashSet<point> visited = new HashSet<>();

    static int explore(int i, int j) {
        Queue<point> q = new ArrayDeque<>();
        int count = 1;
        q.add(new point(i, j));

        while (!q.isEmpty()) {
            point next = q.poll();
            int in = next.i();
            int jn = next.j();

            for (int[] space : possible) {
                int nexti = in + space[1];
                int nextj = jn + space[0];

                if (nexti < rows && nextj < columns && nexti >= 0 && nextj >= 0) {
                    point p = new point(nexti, nextj);

                    if (grid[nexti].charAt(nextj) == '.') {
                        if (!visited.contains(p)) {
                            visited.add(p);
                            q.add(p);
                            count++;
                        }
                    }
                }
            }
        }

        return count;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        long tiles = Long.parseLong(reader.readLine());
        rows = Integer.parseInt(reader.readLine());
        columns = Integer.parseInt(reader.readLine());

        grid = new String[rows];

        for (int i = 0; i < rows; i++) {
            grid[i] = reader.readLine();
        }

        ArrayList<Integer> rooms = new ArrayList<>();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                point a = new point(i, j);
                if (grid[i].charAt(j) == '.' && !visited.contains(a)) {
                    visited.add(a);
                    rooms.add(explore(i, j));
                }
            }
        }

        rooms.sort(new Comparator<Integer>() {
            @Override
            public int compare(Integer integer, Integer t1) {
                return Integer.compare(t1, integer);
            }
        });
        int roomCount = 0;

        while (!rooms.isEmpty() && tiles - rooms.get(0) >= 0) {
            tiles -= rooms.get(0);
            rooms.remove(0);
            roomCount++;
        }

        if (roomCount > 1 || roomCount == 0) System.out.println(roomCount + " rooms, " + tiles + " square metre(s) " +
                "left over");
        else System.out.println(roomCount + " room, " + tiles + " square metre(s) left over");
    }
}
