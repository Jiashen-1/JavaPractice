package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class VM7WC163GoldHelloOfficer {
    static int N, M, B, Q, nextEdge = 0;
    static int[] to, next, head, weight;

    static void addEdge(int a, int b, int w) {
        weight[nextEdge] = w;
        to[nextEdge] = b;
        next[nextEdge] = head[a];
        head[a] = nextEdge;
        nextEdge++;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        N = g(t); M = g(t); B = g(t); Q = g(t);
        to = new int[2*M + 1]; next = new int[2*M + 1]; head = new int[N + 1]; weight = new int[2*M + 1];
        Arrays.fill(head, -1);
        for (int i = 0; i < M; i++) {
            StringTokenizer t1 = new StringTokenizer(reader.readLine());
            int X = g(t1), Y = g(t1), Z = g(t1);
            addEdge(X, Y, Z); addEdge(Y, X, Z);
        }

        //Dijkstra
        int[] dis = new int[N + 1];
        Arrays.fill(dis, Integer.MAX_VALUE);
        dis[B] = 0;
        PriorityQueue<int[]> q = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        q.add(new int[]{B, 0});

        while (!q.isEmpty()) {
            int[] n = q.poll(); int v = n[0]; int d = n[1];

            if (d == dis[v]) {
                for(int i = head[v]; i != -1; i = next[i]) {
                    int val = d + weight[i];
                    if (val < dis[to[i]]) {
                        dis[to[i]] = val; q.add(new int[]{to[i], val});
                    }
                }
            }
        }

        for (int i = 0; i < Q; i++) {
            int A = Integer.parseInt(reader.readLine());
            System.out.println(dis[A] != Integer.MAX_VALUE ? dis[A] : -1);

        }
    }

    static int g(StringTokenizer b) { return Integer.parseInt(b.nextToken()); }
}
