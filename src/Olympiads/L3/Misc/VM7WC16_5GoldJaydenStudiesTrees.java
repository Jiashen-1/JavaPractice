package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.StringTokenizer;

public class VM7WC16_5GoldJaydenStudiesTrees {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(reader.readLine());
        ArrayList<Integer>[] tree = new ArrayList[N + 1];
        for (int i = 0; i < N + 1; i++) {tree[i] = new ArrayList<>();}

        for (int i = 0; i < N - 1; i++) {
            StringTokenizer t = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(t.nextToken());
            int b = Integer.parseInt(t.nextToken());
            tree[a].add(b);
            tree[b].add(a);
        }

        // bfs 2 time
        int point1 = -1;

        {
            boolean[] v = new boolean[N + 1];
            Queue<Integer> q = new ArrayDeque<>();
            int[] d = new int[N + 1];
            int max = 1;

            q.add(1);
            v[1] = true;

            while (!q.isEmpty()) {
                int next = q.poll();

                for (int i : tree[next]) {
                    if (!v[i]) {
                        v[i] = true;
                        q.add(i);
                        d[i] = d[next] + 1;
                        if (d[i] > d[max]) max = i;
                    }
                }
            }

            point1 = max;
        }

        {
            boolean[] v = new boolean[N + 1];
            Queue<Integer> q = new ArrayDeque<>();
            int[] d = new int[N + 1];
            int max = point1;

            q.add(point1);
            v[point1] = true;

            while (!q.isEmpty()) {
                int next = q.poll();

                for (int i : tree[next]) {
                    if (!v[i]) {
                        v[i] = true;
                        q.add(i);
                        d[i] = d[next] + 1;
                        if (d[i] > d[max]) max = i;
                    }
                }
            }

            System.out.println(d[max]);
        }
    }
}
