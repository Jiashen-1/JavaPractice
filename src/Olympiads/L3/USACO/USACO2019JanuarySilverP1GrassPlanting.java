package Olympiads.L3.USACO;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.StringTokenizer;

public class USACO2019JanuarySilverP1GrassPlanting {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(reader.readLine());
        ArrayList<Integer>[] tree = new ArrayList[N + 1];
        for(int i = 0; i < N + 1; i++) tree[i] = new ArrayList<>();

        for (int i = 0; i < N - 1; i++) {
            StringTokenizer t = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(t.nextToken());
            int b = Integer.parseInt(t.nextToken());
            tree[a].add(b);
            tree[b].add(a);
        }

        boolean[] v = new boolean[N + 1];
        boolean[] vIteration = new boolean[N + 1];
        Queue<Integer> q = new ArrayDeque<>();
        int currentMax = 0;
        q.add(1);
        vIteration[1] = true;

        while (!q.isEmpty()) {
            int next = q.poll();
            int adjacentNodes = 1 + tree[next].size();
            int visitedNodes = 0;

            for(int i : tree[next]) {
                if (v[i]) visitedNodes++;
                v[i] = true;

                if (!vIteration[i]) {
                    vIteration[i] = true;
                    q.add(i);
                }
            }
            v[next] = true;

            int need = (currentMax - visitedNodes) - (adjacentNodes - visitedNodes);

            if (need < 0) currentMax += Math.abs(need);
        }

        System.out.println(currentMax);
    }
}
