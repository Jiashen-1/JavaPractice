package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class CCC15S4 {
    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static int nextEdge = 0, K, N, M, A, B;
    static int[] next, time, hull, head, to;

    static void addEdge(int a, int b, int t, int h) {
        time[nextEdge] = t;
        hull[nextEdge] = h;
        to[nextEdge] = b;
        next[nextEdge] = head[a];
        head[a] = nextEdge;
        nextEdge++;
    }

    static int g(StringTokenizer t) { return Integer.parseInt(t.nextToken()); }
    static int rl() throws Exception { return Integer.parseInt(reader.readLine()); }

    public static void main(String[] args) throws Exception {
        StringTokenizer t1 = new StringTokenizer(reader.readLine());
        K = g(t1); N = g(t1); M = g(t1);
        next = new int[2*M+1]; hull = new int[2*M+1]; to = new int[2*M+1]; time = new int[2*M+1]; head = new int[N+1];
        Arrays.fill(head, -1);
        for (int i = 0; i < M; i++) {
            StringTokenizer t2 = new StringTokenizer(reader.readLine());
            int a = g(t2), b = g(t2), t = g(t2), h = g(t2);
            addEdge(a, b, t, h);
            addEdge(b, a, t, h);
        }
        StringTokenizer t3 = new StringTokenizer(reader.readLine());
        A = g(t3); B = g(t3);

        HashMap<Integer, Integer>[] dis = new HashMap[N + 1];
        for(int i = 0; i <= N; i++) { dis[i] = new HashMap<>(); }
        dis[A].put(0, 0);
        PriorityQueue<int[]> q =
                new PriorityQueue<>(Comparator.comparingInt((int[] a) -> a[1]).thenComparingInt(a -> a[2]));
        q.add(new int[]{A, 0, 0});

        while (!q.isEmpty()) {
            int[] n = q.poll();

            if (n[0] == B) {
                System.out.println(n[1]); return;
            }

            if (n[1] <= dis[n[0]].get(n[2])) {
                for(int i = head[n[0]]; i != -1; i = next[i]) {
                    int hullNext = n[2] + hull[i];
                    int valNext = n[1] + time[i];

                    if (hullNext < K && valNext < dis[to[i]].getOrDefault(hullNext, Integer.MAX_VALUE)) {
                        dis[to[i]].put(hullNext, valNext);
                        q.add(new int[]{to[i], valNext, hullNext});
                    }
                }
            }
        }

        System.out.println(-1);
    }
}
