package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Comparator;
import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class CCC15S4 {
    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static int nextEdge, K, N, M;
    static int[] next, time, hull, head, to;

    static void addEdge(int a, int b, int t, int h) {
        time[nextEdge] = t;
        hull[nextEdge] = h;
        to[nextEdge] = b;
        next[nextEdge] = head[a];
        head[a] = nextEdge;
        nextEdge++;
    }

    static int g(StringTokenizer t) { return Integer.parseInt(t.nextToken()); }
    static int rl() throws Exception { return Integer.parseInt(reader.readLine()); }

    public static void main(String[] args) throws Exception {
        StringTokenizer t1 = new StringTokenizer(reader.readLine());
        K = g(t1); N = g(t1); M = g(t1);
        for (int i = 0; i < M; i++) {
            StringTokenizer t2 = new StringTokenizer(reader.readLine());
            int a = g(t2), b = g(t2), t = g(t2), h = g(t2);
            addEdge(a, b, t, h);
            addEdge(b, a, t, h);
        }

        HashMap<Integer, Integer>[] dis = new HashMap[N + 1];
        for(int i = 0; i <= N; i++) { dis[i] = new HashMap<>(); }
        dis[1].put(0, 0);
        PriorityQueue<int[]> q =
                new PriorityQueue<>(Comparator.comparingInt((int[] a) -> a[2]).thenComparingInt(a -> a[3]));
        q.add(new int[]{1, 0, 0});
        int min = Integer.MAX_VALUE;

        while (!q.isEmpty()) {
            int[] n = q.poll();

            if (n[1] < dis[n[0]].get(n[2])) {

            }
        }
    }
}
