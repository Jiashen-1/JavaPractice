package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class GraphContest2P3Trees {
    static int[][] graph;
    static int N;
    static boolean[] visited;

    public static int dfs(int par, int n) {
        int count = 0;

        for (int i = 0; i < N; i++) {
            if (graph[n][i] != 0) {
                if (i != par) {
                    if (!visited[i]) {
                        visited[i] = true;
                        count += dfs(n, i);
                    } else {
                        count++;
                        graph[n][i] = 0;
                        graph[i][n] = 0;
                    }
                }
            }
        }

        return count;
    }

    public static void main(String[] args) throws Exception{
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(reader.readLine());
        graph = new int[N][N];
        visited = new boolean[N];

        for (int i = 0; i < N; i++) {
            StringTokenizer t = new StringTokenizer(reader.readLine());
            for (int j = 0; j < N; j++) {
                graph[i][j] = Integer.parseInt(t.nextToken());
            }
        }
        visited[0] = true;
        System.out.println(dfs(-1, 0));
    }
}
