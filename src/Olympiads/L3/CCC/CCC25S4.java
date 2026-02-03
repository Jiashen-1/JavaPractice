package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

record Triple(int a, int b, int c) {}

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
        N = g(t); M = g(t); next = new int[5000001]; to = new int[5000001]; weight = new int[5000001]; head =
                new int[M+1];
        Arrays.fill(head, -1);
        Triple[] edgeDirectory = new Triple[M + 1];

        Comparator<Integer> comp =
                Comparator.comparingInt((Integer a) -> edgeDirectory[a].c())
                        .thenComparingInt(a -> edgeDirectory[a].a())
                        .thenComparingInt(a -> edgeDirectory[a].b());
        TreeSet<Integer>[] edges = new TreeSet[N + 1]; for(int i = 0; i <= N; i++) { edges[i] = new TreeSet<>(comp); }
        ArrayList<Integer> endEdges = new ArrayList<>();

        for (int i = 1; i <= M; i++) {
            StringTokenizer t1 = new StringTokenizer(reader.readLine());
            int a = g(t1), b = g(t1), c = g(t1);
            edgeDirectory[i] = new Triple(a, b, c);
            edges[a].add(i);
            edges[b].add(i);
            if (a == N || b == N) endEdges.add(i);
        }
        int firstEdge = edges[1].first();
        int firstWeight = edgeDirectory[firstEdge].c();
        addEdge(0, firstEdge, firstWeight);

        for (int i = 1; i <= N; i++) {
            Iterator<Integer> iterator = edges[i].iterator();
            int prev = iterator.next();
            while (iterator.hasNext()) {
                int nextIteration = iterator.next();
                int weight = Math.abs(edgeDirectory[prev].c() - edgeDirectory[nextIteration].c());
                addEdge(prev, nextIteration, weight); addEdge(nextIteration, prev, weight);
                prev = nextIteration;
            }
        }

        long[] dis = new long[M + 1]; Arrays.fill(dis, Long.MAX_VALUE); dis[0] = 0;
        PriorityQueue<long[]> q = new PriorityQueue<>(Comparator.comparing(a -> a[1]));
        q.add(new long[]{0L, 0});

        while (!q.isEmpty()) {
            long[] n = q.poll();
            int i = Math.toIntExact(n[0]);
            long distance = n[1];
            if (distance > dis[i]) continue;

            for (int j = head[i]; j != -1; j = next[j]) {
                long val = distance + weight[j];
                int target = to[j];
                if (val < dis[target]) {
                    dis[target] = val;
                    q.add(new long[]{target, val});
                }
            }
        }

        long minDis = Long.MAX_VALUE;
        for(int i : endEdges) {
            minDis = Math.min(minDis, dis[i]);
        }
        System.out.println(minDis);
    }
}
