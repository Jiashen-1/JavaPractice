package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.StringTokenizer;

public class MockCCC18J5 {
    static HashSet<Integer>[] graph;
    static boolean[] visited;
    static int bEdgeA;
    static int bEdgeB;

    static boolean dfs(int currP, int goalP) {
        if (currP == goalP) return true;

        for (int i : graph[currP]) {
            if (!visited[i] && !(bEdgeA == currP && i == bEdgeB)) {
                visited[i] = true;
                boolean works = dfs(i, goalP);
                if (works) return true;
            }
        }

        return false;
    }

    public static void main(String[] args) throws Exception{
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer NM = new StringTokenizer(reader.readLine());
        int N = Integer.parseInt(NM.nextToken());
        int M = Integer.parseInt(NM.nextToken());

        graph = new HashSet[N + 1];
        for(int i = 0; i < N + 1; i++) graph[i] = new HashSet<>();
        int[][] pairs = new int[M][2];

        visited = new boolean[N + 1];

        for (int i = 0; i < M; i++) {
            StringTokenizer t = new StringTokenizer(reader.readLine());
            int si = Integer.parseInt(t.nextToken());
            int ti = Integer.parseInt(t.nextToken());
            graph[si].add(ti);
            pairs[i][0] = si;
            pairs[i][1] = ti;
        }

        for (int i = 0; i < M; i++) {
            int a = pairs[i][0];
            int b = pairs[i][1];

            visited[1] = true;
            bEdgeA = a;
            bEdgeB = b;
            boolean works = dfs(1, N);

            if (works) System.out.println("YES");
            else System.out.println("NO");

            visited = new boolean[N + 1];
        }
    }
}