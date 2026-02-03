package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class CCC23S4 {
    static int N, M, e = 0;
    static int[] cost, to, next, head, length;
    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void addEdge(int a, int b, int l, int c) {
        cost[e] = c;
        length[e] = l;
        to[e] = b;
        next[e] = head[a];
        head[a] = e++;
    }

    static void removePrevEdge(int a) {
        head[a] = next[head[a]];
        e--;
    }

    static int rl() throws Exception { return Integer.parseInt(reader.readLine()); }
    static void st() throws Exception { t = new StringTokenizer(reader.readLine());}
    static int g() { return Integer.parseInt(t.nextToken()); }

    static long getDis(int[] n) {
        PriorityQueue<long[]> q = new PriorityQueue<>(Comparator.comparingLong(a -> a[1]));
        q.add(new long[]{n[0], 0});
        long[] dis = new long[N + 1];
        Arrays.fill(dis, Long.MAX_VALUE);
        dis[n[0]] = 0;

        while (!q.isEmpty()) {
            long[] n2 = q.poll();
            int node = Math.toIntExact(n2[0]);
            if (node == n[1]) break;
            if (dis[node] > n2[1]) continue;
            for (int i = head[node]; i != -1; i = next[i]) {
                long val = n2[1] + length[i];
                if (val < dis[to[i]]) {
                    dis[to[i]] = val;
                    q.add(new long[]{to[i], val});
                }
            }
        }

        return dis[n[1]];
    }

    public static void main(String[] args) throws Exception {
        st();
        N = g(); M = g();
        cost = new int[2 * M + 1]; to = new int[2 * M + 1]; length = new int[2 * M + 1]; next = new int[2 * M + 1]; head = new int[N + 1];
        Arrays.fill(head, -1);
        PriorityQueue<int[]> qEdge =
                new PriorityQueue<>(Comparator.comparingInt((int[] a) -> a[2]).thenComparingInt(a -> a[3]));

        for (int i = 0; i < M; i++) {
            st();
            int u = g(), v = g(), l = g(), c = g();
            qEdge.add(new int[]{u, v, l, c});
        }

        long cost = 0;

        while (!qEdge.isEmpty()) {
            int[] n = qEdge.poll();
            //dijkstra stuffs
            long before = getDis(n);
            addEdge(n[0], n[1], n[2], n[3]);
            addEdge(n[1], n[0], n[2], n[3]);
            long after = getDis(n);
            if (after < before) cost += n[3];
            else {
                removePrevEdge(n[1]);
                removePrevEdge(n[0]);
            }
        }

        System.out.println(cost);
    }
}
