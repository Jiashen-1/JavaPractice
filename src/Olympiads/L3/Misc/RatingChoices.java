package Olympiads.L3.Misc;

import java.io.*;
import java.util.*;
//https://dmoj.ca/problem/sac22cc2p3

public class RatingChoices {
    static int e = 0;
    static int[] rating, to, next, head;

    static void addEdge(int a, int b, int rate) {
        rating[e] = -rate;
        to[e] = b;
        next[e] = head[a];
        head[a] = e++;
    }

    public static void main(String[] args) throws Exception {
        get();
        int N = g();
        long R = g();
        rating = new int[600000];
        to = new int[600000];
        next = new int[600000];
        head = new int[300000];

        Arrays.fill(head, -1);

        for (int i = 0; i < ((1 << N) - 1); i++) {
            get();
            int u = g(), v = g(), w = g(), d = g();
            addEdge(u, v, d);
            addEdge(u, w, 0);
        }

        boolean[] inQ = new boolean[300000];
        inQ[1] = true;
        Queue<Integer> q = new ArrayDeque<>();
        q.add(1);
        long[] dis = new long[300000];
        Arrays.fill(dis, Long.MAX_VALUE);
        dis[1] = -R;
        long currMax = R;

        while (!q.isEmpty()) {
            int n = q.poll();
            currMax = Math.max(currMax, -dis[n]);
            inQ[n] = false;
            for(int i = head[n]; i != -1; i = next[i]) {
                long val = dis[n] + rating[i];
                if (val < dis[to[i]]) {
                    dis[to[i]] = val;
                    if (!inQ[to[i]]) {
                        inQ[to[i]] = true;
                        q.add(to[i]);
                    }
                }
            }
        }

        System.out.println(currMax);
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
}
