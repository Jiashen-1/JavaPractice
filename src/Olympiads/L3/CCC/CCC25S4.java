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
        N = g(t); M = g(t); next = new int[5000001]; to = new int[5000001]; weight = new int[5000001]; head =
                new int[M+1];
        Arrays.fill(head, -1);
        Comparator<Pair> comp = (ints, t1) -> Integer.compare(t1.b(), ints.b());
        TreeSet<Pair>[] edges = new TreeSet[N + 1]; for(int i = 0; i <= N; i++) { edges[i] = new TreeSet<>(comp); }

        for (int i = 0; i < M; i++) {
            StringTokenizer t1 = new StringTokenizer(reader.readLine());
            int a = g(t1), b = g(t1), c = g(t1);
            edges[a].add(new Pair(b, c)); edges[b].add(new Pair(a, c));
        }
        for (int i = 0; i < N; i++) {
            HashSet<Pair> s = new HashSet<>();
            Iterator<Pair> iterator = edges[i].iterator();


            while (iterator.hasNext()) {
                Pair n = iterator.next();
                if (!s.contains(n)) {

                }
            }
        }
    }
}
