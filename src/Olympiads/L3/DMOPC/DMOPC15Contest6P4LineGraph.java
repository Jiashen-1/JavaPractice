package Olympiads.L3.DMOPC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

class DSU {
    int[] parent;
    int[] rank;

    public DSU(int n) {
        parent = new int[n + 1];
        rank = new int[n + 1];
        for (int i = 1; i <= n; i++) parent[i] = i;
    }

    public int findParent(int x) {
        if (parent[x] != x) parent[x] = findParent(parent[x]);
        return parent[x];
    }

    public void union(int a, int b) {
        int aParent = findParent(a), bParent = findParent(b);;

        if (rank[aParent] > rank[bParent]) parent[bParent] = aParent;
        else {
            parent[aParent] = bParent;
            if (rank[aParent] == rank[bParent]) rank[bParent]++;
        }
    }
}

record Edge(int a, int b, int weight) {}

public class DMOPC15Contest6P4LineGraph {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int N = Integer.parseInt(t.nextToken());
        int K = Integer.parseInt(t.nextToken());
        int edges = 0;
        long weight = 0;

        PriorityQueue<Edge> q = new PriorityQueue<>(Comparator.comparingInt(Edge::weight));
        StringTokenizer t1 = new StringTokenizer(reader.readLine());

        for (int i = 1; i < N; i++) {
            int a = Integer.parseInt(t1.nextToken());
            q.add(new Edge(i, i + 1, a));
            if (i + K <= N) q.add(new Edge(i, i + K, 0));
        }

        DSU dsu = new DSU(N);

        while (!q.isEmpty() && edges < N - 1) {
            Edge next = q.poll();

            if (dsu.findParent(next.a()) != dsu.findParent(next.b())) { edges++; weight += next.weight(); dsu.union(next.a(), next.b());}
        }

        System.out.println(weight);
    }
}
