package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class CCC09S4 {
    static BufferedReader reader;
    static int nextEdge = 0;
    static int[] to, weight, next, head;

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
        reader = new BufferedReader(new InputStreamReader(System.in));
        int N = rl(), T = rl();
        to = new int[2*T+1]; weight = new int[2*T+1]; next = new int[2*T+1]; head = new int[N + 1];
        Arrays.fill(head, -1);
        for (int i = 0; i < T; i++) {
            StringTokenizer t = new StringTokenizer(reader.readLine()); int a = g(t), b = g(t), w = g(t);
            addEdge(a, b, w); addEdge(b, a, w);
        }

        int K = rl();
        int[][] pencils = new int[K][2];
        for(int i = 0; i < K; i++) {
            StringTokenizer t = new StringTokenizer(reader.readLine());
            int z = Integer.parseInt(t.nextToken()), P = Integer.parseInt(t.nextToken());
            pencils[i] = new int[]{z, P};
        }

        int D = rl();
        PriorityQueue<int[]> q = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        q.add(new int[]{D, 0});
        int[] dis = new int[N + 1];
        Arrays.fill(dis, Integer.MAX_VALUE);
        dis[D] = 0;

        while (!q.isEmpty()) {
            int[] n = q.poll();

            if (n[1] <= dis[n[0]]) {
                for(int i = head[n[0]]; i != -1; i = next[i]) {
                    int val = dis[n[0]] + weight[i];
                    if (val < dis[to[i]]) {
                        dis[to[i]] = val;
                        q.add(new int[]{to[i], val});
                    }
                }
            }
        }

        int min = Integer.MAX_VALUE;
        for(int[] pencil : pencils) {
            int z = pencil[0];
            int p = pencil[1];
            min = Math.min(min, dis[z] + p);
        }
        System.out.println(min);
    }
}