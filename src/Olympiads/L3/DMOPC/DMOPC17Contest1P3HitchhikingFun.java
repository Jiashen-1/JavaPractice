package Olympiads.L3.DMOPC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class DMOPC17Contest1P3HitchhikingFun {
    static int N, M;

    public static void main(String[] args) throws Exception {
        get();
        N = g(); M = g();
        ArrayList<int[]>[] adj = new ArrayList[N + 1];
        for (int i = 0; i <= N; i++) {
            adj[i] = new ArrayList<>();
        }
        for (int i = 0; i < M; i++) {
            get();
            int a = g(), b = g(), c = g();
            adj[a].add(new int[]{b, c});
            adj[b].add(new int[]{a, c});
        }

        TreeMap<Integer, Integer>[] dis = new TreeMap[N + 1];
        for (int i = 0; i <= N; i++) {
            dis[i] = new TreeMap<>();
        }
        dis[1].put(0, 0);
        PriorityQueue<int[]> q =
                new PriorityQueue<>(Comparator.comparing((int[] a) -> a[1]).thenComparingInt(a -> a[2]));
        q.add(new int[]{1, 0, 0});

        while (!q.isEmpty()) {
            int[] next = q.poll();
            int node = next[0], danger = next[1], d = next[2];
            if (dis[node].firstKey() < danger) continue;
            if (dis[node].getOrDefault(danger, Integer.MAX_VALUE) < d) continue;
            for(int[] edge : adj[node]) {
                int newDanger = danger + edge[1];
                int nextNode = edge[0];
                if (d + 1 < dis[nextNode].getOrDefault(newDanger, Integer.MAX_VALUE) || newDanger < dis[nextNode].firstKey()) {
                    dis[nextNode].put(newDanger, d + 1);
                    q.add(new int[]{nextNode, newDanger, d + 1});
                }
            }
        }

        System.out.println(dis[N].isEmpty() ? -1 : dis[N].firstKey() + " " + dis[N].firstEntry().getValue());
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
}
