package Olympiads.L3.DMOPC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

record bfsData(int a, int[] b) {};

public class DMOPC14Contest4P6SaveNagato {
    static int N;
    static ArrayList<Integer>[] map;

    static bfsData furthestPointFrom(int point) {
        boolean[] visited = new boolean[N + 1];
        int[] distance = new int[N + 1];
        Queue<Integer> q = new ArrayDeque<>();
        q.add(point);
        visited[point] = true;

        int max = point;
        while (!q.isEmpty()) {
            int next = q.poll();

            for (int i : map[next]) {
                if (!visited[i]) {
                    visited[i] = true;
                    q.add(i);
                    distance[i] = distance[next] + 1;
                    if (distance[i] > distance[max]) max = i;
                }
            }
        }

        return new bfsData(max, distance);
    }

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(reader.readLine());
        map = new ArrayList[N + 1];
        for (int i = 0; i < N + 1; i++) map[i] = new ArrayList<>();

        for (int i = 0; i < N - 1; i++) {
            StringTokenizer t = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(t.nextToken());
            int b = Integer.parseInt(t.nextToken());
            map[a].add(b);
            map[b].add(a);
        }

        //getting diameter
        bfsData point1Data = furthestPointFrom(1);
        bfsData point2Data = furthestPointFrom(point1Data.a());

        int[] point1Distances = point2Data.b();
        int[] point2Distances = furthestPointFrom(point2Data.a()).b();

        for (int i = 1; i < N + 1; i++) {
            int dis1 = point1Distances[i];
            int dis2 = point2Distances[i];

            System.out.println(Math.max(dis1, dis2) + 1);
        }
    }
}
