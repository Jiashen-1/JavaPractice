package Olympiads.L3.DMOPC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class DMOPC16Contest4P5MigrantMascot {
    static int e = 0;
    static int[] head, weight, to, next;

    static void addEdge(int a, int b, int w) {
        weight[e] = w;
        to[e] = b;
        next[e] = head[a];
        head[a] = e++;
    }

    public static void main(String[] args) throws Exception{
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int N = Integer.parseInt(t.nextToken()), M = Integer.parseInt(t.nextToken());
        head = new int[N + 1]; weight = new int[2 * M + 1]; to = new int[2 * M + 1]; next = new int[2 * M + 1];
        Arrays.fill(head, -1);

        for (int i = 0; i < M; i++) {
            StringTokenizer t1 = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(t1.nextToken()), b = Integer.parseInt(t1.nextToken()), c =
                    Integer.parseInt(t1.nextToken());
            addEdge(a, b, c);
            addEdge(b, a, c);
        }

        long[] dis = new long[N + 1];
        Arrays.fill(dis, -1);
        PriorityQueue<long[]> q = new PriorityQueue<>((longs, t1) -> Long.compare(t1[1], longs[1]));
        q.add(new long[]{1, Long.MAX_VALUE});
        dis[1] = Long.MAX_VALUE;

        while (!q.isEmpty()) {
            long[] n = q.poll();
            int node = Math.toIntExact(n[0]);
            long distance = n[1];
            if (distance < dis[node]) continue;

            for(int i = head[node]; i != -1; i = next[i]) {
                long val = Math.min(distance, weight[i]);
                int nextNode = to[i];
                if (val > dis[nextNode]) {
                    dis[nextNode] = val;
                    q.add(new long[]{nextNode, val});
                }
            }
        }

        System.out.println(0);
        for (int i = 2; i <= N; i++) {
            System.out.println(dis[i]);
        }
    }
}
