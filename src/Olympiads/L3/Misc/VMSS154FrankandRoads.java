package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class VMSS154FrankandRoads {
    static int nextEdge = 0, T, N, G, M;
    static int[] next, head, v, weight;
    static BufferedReader reader;

    static int g(StringTokenizer t) { return Integer.parseInt(t.nextToken()); }
    static int rl() throws Exception { return Integer.parseInt(reader.readLine()); }
    static void addEdge(int a, int b, int w) {
        v[nextEdge] = b;
        weight[nextEdge] = w;
        next[nextEdge] = head[a];
        head[a] = nextEdge;
        nextEdge++;
    }

    public static void main(String[] args) throws Exception{
        reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        T = g(t); N = g(t); M = g(t); G = g(t);
        int[] gs = new int[G]; next = new int[M + 1]; head = new int[N + 1]; v = new int[M + 1]; weight =
                new int[M + 1]; Arrays.fill(head, -1);
        for (int i = 0; i < G; i++) { gs[i] = rl(); }
        for (int i = 0; i < M; i++) {
            StringTokenizer t1 = new StringTokenizer(reader.readLine());
            int a = g(t1), b = g(t1), w = g(t1);
            addEdge(a, b, w);
        }

        // dijkstra
        int[] dis = new int[N + 1]; Arrays.fill(dis, Integer.MAX_VALUE); dis[0] = 0;
        PriorityQueue<int[]> q = new PriorityQueue<>(Comparator.comparingInt(a -> a[1])); q.add(new int[]{0, 0});

        while (!q.isEmpty()) {
            int[] n = q.poll(); int i = n[0]; int va = n[1];

            if (va > dis[i]) continue;

            for(int j = head[i]; j != -1; j = next[j]) {
                int val = va + weight[j];

                if (val < dis[v[j]]) {
                    dis[v[j]] = val;
                    q.add(new int[]{v[j], val});
                }
            }
        }

        int f = 0;
        for(int g : gs) { if (dis[g] <= T) f++; }
        System.out.println(f);
    }
}
