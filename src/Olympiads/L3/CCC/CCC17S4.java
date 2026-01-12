package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

/*
Sol'n for 11 points
 */

class S417DSU {
    int[] dsu;
    int[] rank;

    public S417DSU(int vertices) {
        this.dsu = new int[vertices + 1];
        this.rank = new int[vertices + 1];

        for(int i = 0; i <= vertices; this.dsu[i] = i++) {
        }

    }

    public int parent(int x) {
        if (this.dsu[x] != x) {
            this.dsu[x] = this.parent(this.dsu[x]);
        }

        return this.dsu[x];
    }

    public void union(int a, int b) {
        int ap = this.parent(a);
        int bp = this.parent(b);
        int rap = this.rank[ap];
        int bap = this.rank[bp];
        if (rap > bap) {
            this.dsu[bp] = ap;
        } else if (bap > rap) {
            this.dsu[ap] = bp;
        } else {
            this.dsu[ap] = bp;
            this.rank[bp]++;
        }

    }
}

public class CCC17S4 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int N = Integer.parseInt(t.nextToken()), M = Integer.parseInt(t.nextToken()), D =
                Integer.parseInt(t.nextToken());
        Comparator<int[]> c = Comparator.comparingInt((int[] ints) ->  ints[2]).thenComparingInt((int[] i) -> i[3]);
        PriorityQueue<int[]> q = new PriorityQueue<>(c);

        for (int i = 0; i < M; i++) {
            StringTokenizer t1 = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(t1.nextToken()), b = Integer.parseInt(t1.nextToken()), w =
                    Integer.parseInt(t1.nextToken());
            if (i < N - 1) {
                q.add(new int[]{a, b, w, 0});
            } else {
                q.add(new int[]{a, b, w, 1});
            }
        }

        S417DSU d = new S417DSU(N);

        int edges = 0;
        int days = 0;
        while (edges < N - 1) {
            int[] next = q.poll();

            if (d.parent(next[0]) != d.parent(next[1])) {
                if (next[3] == 1) days++;
                edges++;
                d.union(next[0], next[1]);
            }
        }
        System.out.println(days);
    }
}
