package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.StringTokenizer;

public class GraphContest3P1TravellingSalesmen {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer nm = new StringTokenizer(reader.readLine());
        int n = Integer.parseInt(nm.nextToken());
        int m = Integer.parseInt(nm.nextToken());

        ArrayList<Integer>[] connect = new ArrayList[n + 1];
        for (int i = 0; i < n + 1; i++) {
            connect[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            StringTokenizer road = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(road.nextToken());
            int b = Integer.parseInt(road.nextToken());
            connect[a].add(b);
            connect[b].add(a);
        }
        boolean[] visited = new boolean[n + 1];
        Queue<Integer> q = new ArrayDeque<>();

        int k = Integer.parseInt(reader.readLine());
        int visitedCount = 0;
        for (int i = 0; i < k; i++) {
            int pos = Integer.parseInt(reader.readLine());
            q.add(pos);
            visited[pos] = true;
            visitedCount++;
        }

        int hours = 0;

        while (visitedCount < n) {
            int s = q.size();
            for (int j = 0; j < s && visitedCount < n; j++) {
                int next = q.poll();

                for (int i : connect[next]) {
                    if (!visited[i]) {
                        visited[i] = true;
                        q.add(i);
                        visitedCount++;
                    }
                }
            }
            hours++;
        }

        System.out.println(hours);
    }
}
