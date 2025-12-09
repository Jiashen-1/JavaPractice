package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

record Pair(int a, int b) {}

public class CCC03S5 {
    static BufferedReader reader;
    static int min = Integer.MAX_VALUE;
    static boolean[] v;
    static HashMap<Integer, Integer>[] newGraph;
    static boolean[] destination;

    static boolean minimum(int curr) {
        boolean des = destination[curr];

        for(Map.Entry<Integer, Integer> e : newGraph[curr].entrySet()) {
            if (!v[e.getKey()]) {
                v[e.getKey()] = true;
                boolean d = minimum(e.getKey());
                des = d || des;
                if (d) min = Math.min(min, e.getValue());
            }
        }

        return des;
    }

    public static void main(String[] args) throws Exception {
        reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer s1 = new StringTokenizer(reader.readLine());
        int c = Integer.parseInt(s1.nextToken()), r = Integer.parseInt(s1.nextToken()), d =
                Integer.parseInt(s1.nextToken());
        HashMap<Integer, Integer>[] graph = new HashMap[c + 1];
        for(int i = 0; i <= c; i++) { graph[i] = new HashMap<>(); }
        destination = new boolean[c + 1];
        v = new boolean[c + 1];

        for (int i = 0; i < r; i++) {
            StringTokenizer s2 = new StringTokenizer(reader.readLine());
            int start = Integer.parseInt(s2.nextToken()), end = Integer.parseInt(s2.nextToken()), w =
                    Integer.parseInt(s2.nextToken());
            graph[start].put(end, Math.max(graph[start].getOrDefault(end, w), w));
            graph[end].put(start, Math.max(graph[start].getOrDefault(end, w), w));
        }

        for (int i = 0; i < d; i++) {
            int des = read();
            destination[des] = true;
        }

        PriorityQueue<Pair> q = new PriorityQueue<>((pair, t1) -> Integer.compare(graph[t1.a()].get(t1.b()), graph[pair.a()].get(pair.b())));
        for(Map.Entry<Integer, Integer> e : graph[1].entrySet()) q.add(new Pair(1, e.getKey()));
        boolean[] visited = new boolean[c + 1];
        visited[1] = true;
        int count = 1;
        newGraph = new HashMap[c + 1];
        for(int i = 0; i <= c; i++) { newGraph[i] = new HashMap<>(); }

        while (!q.isEmpty() && count < c) {
            Pair next = q.poll();

            if (!visited[next.b()]) {
                visited[next.b()] = true;
                count++;
                newGraph[next.a()].put(next.b(), graph[next.a()].get(next.b()));
                newGraph[next.b()].put(next.a(), graph[next.b()].get(next.a()));

                for (Map.Entry<Integer, Integer> e : graph[next.b()].entrySet()) {
                    if (!visited[e.getKey()]) {
                        q.add(new Pair(next.b(), e.getKey()));
                    }
                }
            }
        }
        v[1] = true;
        minimum(1);
        System.out.println(min);
    }

    static int read() throws Exception {
        return Integer.parseInt(reader.readLine());
    }
}
