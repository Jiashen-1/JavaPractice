package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.StringTokenizer;

public class ANoisyClass {
    public static void main(String[] args) throws Exception{
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(reader.readLine());
        int M = Integer.parseInt(reader.readLine());
        ArrayList<Integer>[] graph = new ArrayList[N + 1];
        for(int i = 0; i < N + 1; i++) {graph[i] = new ArrayList<>();}
        int[] deg = new int[N + 1];
        for (int i = 0; i < M; i++) {
            StringTokenizer t = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(t.nextToken());
            int b = Integer.parseInt(t.nextToken());
            graph[a].add(b);
            deg[b]++;
        }

        ArrayList<Integer> topo = new ArrayList<>();
        Queue<Integer> q = new ArrayDeque<>();

        for (int i = 1; i < N + 1; i++) {
            if (deg[i] == 0) {
                q.add(i);
            }
        }

        while (!q.isEmpty()) {
            int next = q.poll();
            topo.add(next);

            for(int i : graph[next]) {
                if (--deg[i] == 0) {
                    q.add(i);
                }
            }
        }

        if (topo.size() == N) System.out.println("Y");
        else System.out.println("N");
    }
}
