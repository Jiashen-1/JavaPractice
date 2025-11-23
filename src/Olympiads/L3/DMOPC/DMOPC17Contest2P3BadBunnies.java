package Olympiads.L3.DMOPC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.StringTokenizer;

public class DMOPC17Contest2P3BadBunnies {
    static ArrayList<Integer>[] map;
    static boolean[] rabbits;
    static int n;

    static int bfs(int start) {
        Queue<Integer> q = new ArrayDeque<>();
        boolean[] visited = new boolean[n + 1];
        int[] dis = new int[n + 1];
        visited[start] = true;
        q.add(start);
        if (rabbits[start]) return 0;

        while (!q.isEmpty()) {
            int next = q.poll();

            for(int i : map[next]) {
                if (!visited[i]) {
                    dis[i] = dis[next] + 1;
                    if (rabbits[i]) {
                        return dis[i];
                    }

                    visited[i] = true;
                    q.add(i);
                }
            }
        }

        return 0;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        n = Integer.parseInt(t.nextToken());
        int r = Integer.parseInt(t.nextToken());
        map = new ArrayList[n + 1];
        for (int i = 0; i < n + 1; i++) {
            map[i] = new ArrayList<>();
        }
        rabbits = new boolean[n + 1];

        for (int i = 0; i < n - 1; i++) {
            StringTokenizer ab = new StringTokenizer(reader.readLine());
            int one = Integer.parseInt(ab.nextToken());
            int two = Integer.parseInt(ab.nextToken());
            map[one].add(two);
            map[two].add(one);
        }

        for (int i = 0; i < r; i++) {
            int exist = Integer.parseInt(reader.readLine());
            rabbits[exist] = true;
        }
        StringTokenizer xy = new StringTokenizer(reader.readLine());
        int x = Integer.parseInt(xy.nextToken());
        int y = Integer.parseInt(xy.nextToken());

        int[] parent = new int[n + 1];

        {
            //bfs to path
            Queue<Integer> q = new ArrayDeque<>();
            boolean[] visited = new boolean[n + 1];
            visited[x] = true;
            q.add(x);
            boolean g = false;

            while (!q.isEmpty() && !g) {
                int next = q.poll();

                for (int p : map[next]) {
                    if (!visited[p]) {
                        visited[p] = true;
                        parent[p] = next;
                        q.add(p);

                        if (p == y) {
                            g = true;
                            break;
                        }
                    }
                }
            }
        }

        int next = y;
        int min = Integer.MAX_VALUE;

        while (next != 0) {
            min = Math.min(bfs(next), min);
            next = parent[next];
        }

        System.out.println(min);
    }
}
