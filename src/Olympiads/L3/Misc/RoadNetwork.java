package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

record specialEdge(int a, int b, double weight) {}
record Pair(int a, int b) {}

class DSU_RoadNetwork {
    int[] dsu;
    int[] rank;

    public DSU_RoadNetwork(int vertices) {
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

public class RoadNetwork {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer NM = new StringTokenizer(reader.readLine());
        int N = Integer.parseInt(NM.nextToken()), M = Integer.parseInt(NM.nextToken());
        Pair[] villages = new Pair[N + 1];
        PriorityQueue<specialEdge> q = new PriorityQueue<>(Comparator.comparing(specialEdge::weight));

        for (int i = 0; i < N; i++) {
            StringTokenizer ab = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(ab.nextToken()), b = Integer.parseInt(ab.nextToken());
            villages[i + 1] = new Pair(a, b);
        }

        DSU_RoadNetwork dsu = new DSU_RoadNetwork(N);

        for (int i = 0; i < M; i++) {
            StringTokenizer ab = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(ab.nextToken()), b = Integer.parseInt(ab.nextToken());
            q.add(new specialEdge(a, b, 0));
        }

        for (int i = 1; i < N; i++) {
            for (int j = i + 1; j <= N; j++) {
                Pair x = villages[i], y = villages[j];
                int x1 = x.a(), y1 = x.b(), x2 = y.a(), y2 = y.b();
                q.add(new specialEdge(i, j, Math.sqrt(Math.pow(x2-x1, 2) + Math.pow(y2-y1, 2))));
            }
        }

        int edges = 0;
        double count = 0;

        while (edges < N - 1 && !q.isEmpty()) {
            specialEdge next = q.poll();

            if (dsu.parent(next.a()) != dsu.parent(next.b())) {
                edges++;
                count += next.weight();
                dsu.union(next.a(), next.b());
            }
        }

        System.out.printf("%.02f", count);
    }
}
