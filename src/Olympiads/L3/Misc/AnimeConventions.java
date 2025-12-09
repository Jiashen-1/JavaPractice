package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class DSU_AnimeConventions {
    int[] parent;
    int[] rank;
    public DSU_AnimeConventions(int cities) {
        parent = new int[cities + 1];
        rank = new int[cities + 1];

        for (int i = 1; i <= cities; i++) parent[i] = i;
    }

    public int findParent(int x) {
        if (parent[x] != x) {
            parent[x] = findParent(parent[x]);
        }
        return parent[x];
    }

    public void union(int a, int b) {
        int aParent = findParent(a);
        int bParent = findParent(b);

        if (rank[aParent] > rank[bParent]) {
            parent[bParent] = aParent;
        } else {
            parent[aParent] = bParent;

            if (rank[aParent] == rank[bParent]) rank[bParent]++;
        }
    }
}

public class AnimeConventions {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer NQ = new StringTokenizer(reader.readLine());
        int N = Integer.parseInt(NQ.nextToken());
        int Q = Integer.parseInt(NQ.nextToken());
        DSU_AnimeConventions dsu = new DSU_AnimeConventions(N);

        for (int i = 0; i < Q; i++) {
            StringTokenizer t = new StringTokenizer(reader.readLine());
            String command = t.nextToken();
            int a = Integer.parseInt(t.nextToken());
            int b = Integer.parseInt(t.nextToken());

            if (command.equals("A")) {
                dsu.union(a, b);
            } else {
                int aParent = dsu.findParent(a);
                int bParent = dsu.findParent(b);
                System.out.println(aParent == bParent ? "Y" : "N");
            }
        }
    }
}
