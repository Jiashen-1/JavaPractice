package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

record ChainRulePair(int a, long b) {}

public class ChainRule {
    static int N, M, e = 0;
    static int[] next, to, weight, head;

    static void addEdge(int a, int b, int w) {
        to[e] = b;
        weight[e] = w;
        next[e] = head[a];
        head[a] = e++;
    }

    public static void main(String[] args) throws Exception {
        st();
        N = g(); M = g();
        next = new int[2*M+1]; to = new int[2*M+1]; weight = new int[2*M+1]; head = new int[N+1];
        Arrays.fill(head, -1);
        for (int i = 0; i < M; i++) {
            st();
            int A = g(), B = g(), w = g();
            addEdge(A, B, w);
            addEdge(B, A, w);
        }

        long[] dis = new long[N];
        Arrays.fill(dis, Long.MAX_VALUE);
        dis[0] = 0;
        PriorityQueue<ChainRulePair> q = new PriorityQueue<>(Comparator.comparingLong(ChainRulePair::b));
        q.add(new ChainRulePair(0, 0));

        while (!q.isEmpty()) {
            ChainRulePair n = q.poll();
            int node = n.a();
            long d = n.b();
            if (d > dis[node]) continue;
            for(int i = head[node]; i != -1; i = next[i]) {
                long val = d + weight[i];
                int target = to[i];
                if (val < dis[target]) {
                    dis[target] = val;
                    q.add(new ChainRulePair(target, val));
                }
            }
        }

        long[] dis2 = new long[N];
        Arrays.fill(dis2, Long.MAX_VALUE);
        dis2[N - 1] = 0;
        q.add(new ChainRulePair(N - 1, 0));

        while (!q.isEmpty()) {
            ChainRulePair n = q.poll();
            int node = n.a();
            long d = n.b();
            if (d > dis2[node]) continue;
            for(int i = head[node]; i != -1; i = next[i]) {
                long val = d + weight[i];
                int target = to[i];
                if (val < dis2[target]) {
                    dis2[target] = val;
                    q.add(new ChainRulePair(target, val));
                }
            }
        }

        long maximum = 0;

        for(int i = 0; i < N; i++) {
            maximum = Math.max(maximum, dis[i] + dis2[i]);
        }

        System.out.println(maximum);
    }

    static StringTokenizer t;
    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static int g() { return Integer.parseInt(t.nextToken()); }
    static void st() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int rl() throws Exception { return Integer.parseInt(reader.readLine()); }
}
