package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

record Pair(int a, int b) {}

public class CCC20S2 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int m = Integer.parseInt(reader.readLine());
        int n = Integer.parseInt(reader.readLine());
        HashMap<Integer, ArrayList<Pair>> graph = new HashMap<>();
        int[][] grid = new int[m][n];

        // n is x, m is y

        for (int i = 1; i < m + 1; i++) {
            StringTokenizer t = new StringTokenizer(reader.readLine());
            for (int j = 1; j < n + 1; j++) {
                int val = Integer.parseInt(t.nextToken());
                int pro = j * i;
                graph.putIfAbsent(pro, new ArrayList<>());
                graph.get(pro).add(new Pair(j - 1, i - 1));
                grid[i - 1][j - 1] = val;
            }
        }

        Queue<Pair> q = new ArrayDeque<>();
        q.add(new Pair(0,0));
        boolean[][] visited = new boolean[m][n];

        while (!q.isEmpty()) {
            Pair next = q.poll();
            int nextProduct = grid[next.b()][next.a()];

            if (next.a() == n - 1 && next.b() == m - 1) {
                System.out.println("yes");
                System.exit(0);
            }

            for(Pair i : graph.getOrDefault(nextProduct, new ArrayList<>())) {
                int b = i.b();
                int a = i.a();
                if (!visited[b][a]) {
                    visited[b][a] = true;
                    q.add(i);
                }
            }
        }

        System.out.println("no");
    }
}
