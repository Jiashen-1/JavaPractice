package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

//Problem File: oly20practice29.en.pdf

public class BobsVideoGame {
    static int e = 0;
    static int[] head, weight, to, next;
    static long[][] distances;

    static void addEdge(int a, int b, int w) {
        weight[e] = w;
        to[e] = b;
        next[e] = head[a];
        head[a] = e++;
    }

    static void dijkstra(int a) {
        long[] dis = distances[a];
        Arrays.fill(dis, Long.MAX_VALUE);
        PriorityQueue<long[]> q = new PriorityQueue<>(Comparator.comparingLong(b -> b[1]));
        q.add(new long[]{a, 0});
        dis[a] = 0;

        while (!q.isEmpty()) {
            long[] n = q.poll();
            int node = Math.toIntExact(n[0]);
            long distance = n[1];
            if (distance > dis[node]) continue;

            for(int i = head[node]; i != -1; i = next[i]) {
                long val = Math.max(distance, weight[i]);
                int nextNode = to[i];
                if (val < dis[nextNode]) {
                    dis[nextNode] = val;
                    q.add(new long[]{nextNode, val});
                }
            }
        }
    }

    public static void main(String[] args) throws Exception{
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int N = Integer.parseInt(t.nextToken()), M = Integer.parseInt(t.nextToken()), T = Integer.parseInt(t.nextToken());
        head = new int[N + 1]; weight = new int[2 * M + 1]; to = new int[2 * M + 1]; next = new int[2 * M + 1];
        Arrays.fill(head, -1);

        for (int i = 0; i < M; i++) {
            StringTokenizer t1 = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(t1.nextToken()), b = Integer.parseInt(t1.nextToken()), c =
                    Integer.parseInt(t1.nextToken());
            addEdge(a, b, c);
        }

        distances = new long[N + 1][N + 1];

        for (int i = 1; i <= N; i++) {
            dijkstra(i);
        }

        for (int i = 0; i < T; i++) {
            StringTokenizer t1 = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(t1.nextToken()), b = Integer.parseInt(t1.nextToken());
            System.out.println(distances[a][b] != Long.MAX_VALUE ? distances[a][b] : -1);
        }
    }
}
