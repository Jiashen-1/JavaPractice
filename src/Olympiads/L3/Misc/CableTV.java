package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

record Link(int a, int par, int cost, int danger) {}

public class CableTV {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int N = Integer.parseInt(t.nextToken()), M = Integer.parseInt(t.nextToken());
        ArrayList<Link>[] connections = new ArrayList[N + 1];
        for(int i = 0; i < N + 1; i++) { connections[i] = new ArrayList<>(); }

        boolean[] vertices = new boolean[N + 1];
        vertices[1] = true;
        int vCount = 1;
        int cost = 0;
        int dangers = 0;

        for (int i = 0; i < M; i++) {
            StringTokenizer t1 = new StringTokenizer(reader.readLine());
            int a = get(t1), b = get(t1), c = get(t1), d = get(t1);
            Link e = new Link(a, b, c, d);
            Link f = new Link(b, a, c, d);
            connections[a].add(f);
            connections[b].add(e);
        }

        PriorityQueue<Link> q = new PriorityQueue<>((a, b) -> {
           if (a.danger() != b.danger()) return Integer.compare(a.danger(), b.danger());
           else return Integer.compare(a.cost(), b.cost());
        });

        q.addAll(connections[1]);

        while (vCount != N && !q.isEmpty()) {
            Link next = q.poll();

            if (!vertices[next.a()]) {
                vertices[next.a()] = true;
                dangers += next.danger();
                cost += next.cost();
                vCount++;

                for(Link i : connections[next.a()]) {
                    if (i.a() != next.par()) {
                        q.add(i);
                    }
                }
            }
        }

        System.out.println(dangers + " " + cost);
    }

    static int get(StringTokenizer t) {
        return Integer.parseInt(t.nextToken());
    }
}
