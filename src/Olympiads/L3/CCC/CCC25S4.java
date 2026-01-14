package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class CCC25S4 {
    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

    static int N, M, nextEdge = 0;
    static int[] next, to, weight, head;

    static int rl() throws Exception { return Integer.parseInt(reader.readLine()); }
    static int g(StringTokenizer t) { return Integer.parseInt(t.nextToken()); }

    static void addEdge(int a, int b, int w) {
        to[nextEdge] = b;
        weight[nextEdge] = w;
        next[nextEdge] = head[a];
        head[a] = nextEdge;
        nextEdge++;
    }

    public static void main(String[] args) throws Exception {
        StringTokenizer t = new StringTokenizer(reader.readLine());
        N = g(t); M = g(t); next = new int[M*2+1]; to = new int[M*2+1]; weight = new int[M*2+1]; head = new int[N+1];
        Arrays.fill(head, -1);
        for (int i = 0; i < M; i++) {
            StringTokenizer t1 = new StringTokenizer(reader.readLine());
            int a = g(t1), b = g(t1), c = g(t1);
            addEdge(a, b, c); addEdge(b, a, c);
        }

        long[] dis = new long[N + 1]; Arrays.fill(dis, Integer.MAX_VALUE);
        dis[1] = 0;

        PriorityQueue<long[]> q = new PriorityQueue<>(Comparator.comparingLong(a -> a[1]));
        q.add(new long[]{1, 0});
        ArrayList<Integer>[] chilling = new ArrayList[N + 1];
        for (int i = 0; i <= N; i++) { chilling[i] = new ArrayList<>(); }
        chilling[1].add(0);

        while (!q.isEmpty()) {
            long[] n = q.poll();
            int n0 = Math.toIntExact(n[0]);
            long n1 = n[1];
            if (n0 == N) { System.out.println(n1); return; }
            if (n1 > dis[n0]) continue;
            ArrayList<Integer> chill = chilling[n0];

            for(int i = head[n0]; i != -1; i = next[i]) {
                long val = n1 + Math.abs(chill.get(0) - weight[i]);

                for(int j = 1; j < chill.size(); j++) {
                    val = Math.min(val, n1 + Math.abs(chill.get(j) - weight[i]));
                }
                int v = to[i];
                if (val < dis[v]) {
                    chilling[v] = new ArrayList<>();
                    chilling[v].add(weight[i]);
                    dis[v] = val;
                    q.add(new long[]{v, val});
                } else if (val == dis[v]) {
                    chilling[v].add(weight[i]);
                }
            }
        }
    }
}
