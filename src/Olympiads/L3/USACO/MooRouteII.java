package Olympiads.L3.USACO;
//https://usaco.org/index.php?page=viewproblem2&cpid=1304

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class MooRouteII {
    static int N, M, maxN = (int) 2e5 + 1;
    static int[] airports = new int[maxN];
    static int[] dis = new int[maxN];
    static PriorityQueue<int[]>[] edges = new PriorityQueue[maxN];

    public static void main(String[] args) throws Exception {
        Comparator<int[]> comp = Comparator.comparingInt((int[] a) -> a[1]).reversed();
        for (int i = 0; i < maxN; i++)
            edges[i] = new PriorityQueue<>(comp);

        get();
        N = g(); M = g();
        Arrays.fill(dis, Integer.MAX_VALUE);
        for (int i = 0; i < M; i++) {
            get();
            int c = g(), r = g(), d = g(), s = g();
            edges[c].add(new int[]{d, r, s});
        }
        get();
        for (int i = 1; i <= N; i++) {
            airports[i] = g();
        }
        airports[1] = 0;

        Queue<Integer> q = new ArrayDeque<>();
        q.add(1);
        dis[1] = 0;
        while (!q.isEmpty()) {
            int next = q.poll();

            while (!edges[next].isEmpty() && edges[next].peek()[1] >= dis[next] + airports[next]) {
                int[] edge = edges[next].poll();
                if (edge[2] < dis[edge[0]]) {
                    dis[edge[0]] = edge[2];
                    q.add(edge[0]);
                }
            }
        }

        for (int i = 1; i <= N; i++) {
            if (dis[i] != Integer.MAX_VALUE)
                System.out.println(dis[i]);
            else
                System.out.println(-1);
        }
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
}
