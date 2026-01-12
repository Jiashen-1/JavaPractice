package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

class DSU {
    int[] dsu;
    int[] rank;

    public DSU(int vertices) {
        dsu = new int[vertices + 1];
        rank = new int[vertices + 1];
        for(int i = 0; i <= vertices; i++) { dsu[i] = i; }
    }

    public int parent(int x) {
        if (dsu[x] != x) {
            dsu[x] = parent(dsu[x]);
        }
        return dsu[x];
    }

    public void union(int a, int b) {
        int ap = parent(a);
        int bp = parent(b);
        int rap = rank[ap];
        int bap = rank[bp];

        if (rap > bap) dsu[bp] = ap;
        else if (bap > rap) dsu[ap] = bp;
        else { dsu[ap] = bp; rank[bp]++; }
    }
}

record edge(int a, int b, int weight) {}

public class Disjoint_Set_Test {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int N = Integer.parseInt(t.nextToken()), M = Integer.parseInt(t.nextToken());
        int edgeCount = 0;
        PriorityQueue<edge> q = new PriorityQueue<>(Comparator.comparingInt(edge::weight));

        for (int i = 0; i < M; i++) {
            StringTokenizer t1 = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(t1.nextToken());
            int b = Integer.parseInt(t1.nextToken());
            q.add(new edge(a, b, i));
        }

        DSU_RoadNetwork dsu = new DSU_RoadNetwork(N);
        ArrayList<edge> edges = new ArrayList<>();

        while (!q.isEmpty() && edgeCount < N - 1) {
            edge next = q.poll();

            if (dsu.parent(next.a()) != dsu.parent(next.b())) {
                edges.add(next);
                dsu.union(next.a(), next.b());
                edgeCount++;
            }
        }

        if (edges.size() == N - 1) {
            for(edge i : edges) {
                System.out.println(i.weight() + 1);
            }
        } else {
            System.out.println("Disconnected Graph");
        }
    }
}
