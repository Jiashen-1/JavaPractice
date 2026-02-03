package Olympiads.L3.Misc;

import java.io.*;
import java.util.*;

public class MostlyTalking {
    static int nextEdge = 0, N, M, D;
    static int[] next, to, weight, head;
    static long[] dis;
    static PriorityQueue<long[]> q = new PriorityQueue<>(Comparator.comparingLong(a -> a[1]));

    static void addEdge(int a, int b, int w) {
        to[nextEdge] = b;
        weight[nextEdge] = w;
        next[nextEdge] = head[a];
        head[a] = nextEdge++;
    }

    static void dijkstra() {
        while (!q.isEmpty()) {
            long[] n = q.poll();
            int node = Math.toIntExact(n[0]);
            long nodeDis = n[1];

            if (nodeDis > dis[node]) continue;
            for (int i = head[node]; i != -1; i = next[i]) {
                int nextNode = to[i];
                long val = nodeDis + weight[i];
                if (val < dis[nextNode]) {
                    dis[nextNode] = val;
                    q.add(new long[]{nextNode, val});
                }
            }
        }
    }

    public static void main(String[] args) throws Exception {
        StringTokenizer t = new StringTokenizer(reader.readLine());
        N = g(t); M = g(t);
        next = new int[M + 1]; to = new int[M + 1]; weight = new int[M + 1]; head = new int[N + 1];
        Arrays.fill(head, -1);
        for (int i = 0; i < M; i++) {
            StringTokenizer t1 = new StringTokenizer(reader.readLine());
            int a = g(t1), b = g(t1), w = g(t1);
            addEdge(a, b, w);
        }

        dis = new long[N + 1];
        Arrays.fill(dis, Integer.MAX_VALUE);
        dis[1] = 0;
        q.add(new long[]{1, 0});

        dijkstra();

        long[] dis2 = dis.clone();

        D = rl();
        for (int i = 0; i < D; i++) {
            StringTokenizer t1 = new StringTokenizer(reader.readLine());
            int a = g(t1), b = g(t1), w = g(t1);
            long val = dis[a] + w;
            if (val < dis2[b]) {
                dis2[b] = val;
                q.add(new long[]{b, val});
            }
        }

        dis = dis2;

        dijkstra();

        if (dis[N] == Integer.MAX_VALUE) System.out.println(-1);
        else System.out.println(dis[N]);
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static int rl() throws Exception { return Integer.parseInt(reader.readLine()); }
    static int g(StringTokenizer t) { return Integer.parseInt(t.nextToken()); }
}
