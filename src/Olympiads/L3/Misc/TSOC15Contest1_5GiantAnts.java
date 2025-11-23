package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.StringTokenizer;

public class TSOC15Contest1_5GiantAnts {
    static boolean[][] blocked;
    static ArrayList<Integer>[] c;
    static int intersections;
    static boolean[] v;

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer asd = new StringTokenizer(reader.readLine());
        intersections = Integer.parseInt(asd.nextToken());
        int roads = Integer.parseInt(asd.nextToken());
        v = new boolean[intersections + 1];

        c = new ArrayList[intersections + 1];
        for (int i = 0; i < intersections + 1; i++) {
            c[i] = new ArrayList<>();
        }

        for (int i = 0; i < roads; i++) {
            StringTokenizer ab = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(ab.nextToken());
            int b = Integer.parseInt(ab.nextToken());
            c[a].add(b);
            c[b].add(a);
        }

        ///  /////////////////////////////////////////////////////////////

        blocked = new boolean[26][intersections + 1];

        Queue<Integer> ants = new ArrayDeque<>();
        boolean[] visited = new boolean[intersections + 1];
        int dispensers = Integer.parseInt(reader.readLine());
        for (int i = 0; i < dispensers; i++) {
            int n = Integer.parseInt(reader.readLine());
            ants.add(n);
            visited[n] = true;
        }
        blocked[0] = visited.clone();
        for (int i = 1; i < 26 && !ants.isEmpty(); i++) {
            Queue<Integer> ants2 = new ArrayDeque<>();
            while (!ants.isEmpty()) {
                int next = ants.poll();

                for(int intersection : c[next]) {
                    if (!visited[intersection]) {
                        visited[intersection] = true;
                        ants2.add(intersection);
                    }
                }
            }
            blocked[i] = visited.clone();
            ants = ants2;
        }

        Queue<Integer> car = new ArrayDeque<>();
        car.add(1);
        v[1] = true;
        int[] dis = new int[intersections + 1];

        while (!car.isEmpty()) {
            int next = car.poll();

            for(int i : c[next]) {
                if (!v[i] && !blocked[(dis[next] + 1) / 4][i]) {
                    car.add(i);
                    v[i] = true;
                    dis[i] = dis[next] + 1;
                }
            }
        }

        if (dis[intersections] != 0) {
            System.out.println(dis[intersections]);
        } else {
            System.out.println("sacrifice bobhob314");
        }
    }
}
