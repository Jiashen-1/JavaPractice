package Olympiads.L3.USACO;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class BesslaMotors {
    static int N, M, C, R, K;

    public static void main(String[] args) throws Exception {
        get();
        N = g(); M = g(); C = g(); R = g(); K = g();
        ArrayList<int[]>[] adj = new ArrayList[N + 1];
        for (int i = 0; i < N + 1; i++) {
            adj[i] = new ArrayList<>();
        }

        for (int i = 0; i < M; i++) {
            get();
            int u = g(), v = g(), w = g();
            adj[u].add(new int[]{v, w});
            adj[v].add(new int[]{u, w});
        }

        PriorityQueue<int[]> q = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        Queue<Integer>[] queues = new Queue[N + 1];
        for (int i = 0; i < N + 1; i++) {
            queues[i] = new ArrayDeque<>();
        }
        for (int i = 1; i <= C; i++) {
            q.add(new int[]{i, 0, i});
            //node, dis, origin
        }

        while (!q.isEmpty()) {
            int[] next = q.poll();
            int node = next[0], dis = next[1], origin = next[2];
            if (queues[node].size() >= K || queues[node].contains(origin)) continue;
            queues[node].add(origin);
            for (int[] edge : adj[node]) {
                int v = edge[0], w = edge[1];
                if (dis + w <= R) {
                    q.add(new int[]{v, dis + w, origin});
                }
            }
        }

        StringBuilder b = new StringBuilder();
        int count = 0;
        for (int i = C + 1; i <= N; i++) {
            if (queues[i].size() == K) {
                count++;
                b.append(i).append("\n");
            }
        }

        System.out.println(count);
        System.out.println(b.toString().strip());
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
}
