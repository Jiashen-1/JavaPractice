package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class VisitingGrandma {
    static int N, M, nextEdge = 0, m = 700*699;
    static int[] next = new int[m], to = new int[m], weight = new int[m], head;
    static boolean[] isM;
    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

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
        N = rl(); isM = new boolean[N + 1]; head = new int[N + 1];
        Arrays.fill(head, -1);
        for (int i = 0; i < N; i++) {
            StringTokenizer t = new StringTokenizer(reader.readLine());
            for (int j = 0; j < N; j++) {
                int w = g(t);
                if (j != i) { addEdge(i + 1, j + 1, w); }
            }
        }
        M = rl();
        StringTokenizer t = new StringTokenizer(reader.readLine());
        for (int i = 0; i < M; i++) {
            int v = g(t); isM[v] = true;
        }
        //
        int[][] disToM = new int[N + 1][2];
        for(int i = 0; i <= N; i++) { disToM[i][0] = Integer.MAX_VALUE; }
        disToM[1][0] = 0; disToM[1][1] = 1;
        PriorityQueue<int[]> q = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        q.add(new int[]{1, 0});

        while (!q.isEmpty()) {
            int[] n = q.poll(); int i = n[0], d = n[1];
            if (d > disToM[i][0]) continue;
            for(int j = head[i]; j != -1; j = next[j]) {
                int val = d + weight[j], towards = to[j];
                if (val < disToM[towards][0]) {
                    disToM[towards][0] = val;
                    disToM[towards][1] = disToM[i][1];
                    q.add(new int[]{towards, val});
                } else if (val == disToM[towards][0]) {
                    disToM[towards][1] += disToM[i][1] % 1000000;
                }
            }
        }

        int[][] disToN = new int[N + 1][2];
        for(int i = 0; i <= N; i++) { disToN[i][0] = Integer.MAX_VALUE; }
        for(int i = 0; i <= N; i++) {
            if (isM[i]) {
                disToN[i][0] = disToM[i][0];
                disToN[i][1] = disToM[i][1];
                q.add(new int[]{i, disToN[i][0]});
            }
        }

        while (!q.isEmpty()) {
            int[] n = q.poll(); int i = n[0], d = n[1];
            if (d > disToN[i][0]) continue;
            for(int j = head[i]; j != -1; j = next[j]) {
                int val = d + weight[j], towards = to[j];
                if (val < disToN[towards][0] && !isM[towards]) {
                    disToN[towards][0] = val;
                    disToN[towards][1] = disToN[i][1];
                    q.add(new int[]{towards, val});
                } else if (val == disToN[towards][0] && !isM[towards]) {
                    disToN[towards][1] += disToN[i][1] % 1000000;
                }
            }
        }

        System.out.println(disToN[N][0] + " " + disToN[N][1] % 1000000);
    }
}
