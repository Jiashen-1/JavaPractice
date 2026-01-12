package Olympiads.L3.DMOPC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class WishUponAStartDSU {
    int[] d;
    int[] size;
    int[] edges;

    public WishUponAStartDSU(int n) {
        d = new int[n + 1];
        for(int i = 0; i <= n; i++) { d[i] = i; }
        size = new int[n + 1];
        Arrays.fill(size, 1);
        edges = new int[n + 1];
    }

    public int findParent(int x) {
        if (d[x] != x) d[x] = findParent(d[x]);
        return d[x];
    }

    public void union(int a, int b) {
        a = findParent(a);
        b = findParent(b);

        if (a != b) {
            d[a] = b;
            size[b] += size[a];
            edges[b] += edges[a];
        }
        edges[b]++;
    }
}

public class DMOPC18Contest6P3WishUponaStar {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int N = Integer.parseInt(t.nextToken()), M = Integer.parseInt(t.nextToken());
        WishUponAStartDSU dsu = new WishUponAStartDSU(N);

        for (int i = 0; i < M; i++) {
            StringTokenizer m = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(m.nextToken()), b = Integer.parseInt(m.nextToken());
            dsu.union(a, b);
        }
        int count = 0;
        boolean[] visited = new boolean[N + 1];

        for (int i = 1; i <= N; i++) {
            int parent = dsu.findParent(i);
            if (!visited[parent]) {
                //System.out.println(parent + " " + dsu.edges[parent]);
                count += Math.max(0, dsu.edges[parent] - (dsu.size[parent] - 1));
                visited[parent] = true;
            }
        }

        if (count > 1) System.out.println("NO");
        else System.out.println("YES");
    }
}
