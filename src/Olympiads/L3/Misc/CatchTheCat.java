package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Queue;
import java.util.StringTokenizer;

public class CatchTheCat {
    static int[] choices(int x) {
        return new int[]{x + 1, x - 1, x * 2};
    }

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer xy = new StringTokenizer(reader.readLine());
        int x = Integer.parseInt(xy.nextToken());
        int y = Integer.parseInt(xy.nextToken());
        reader.close();

        Queue<Integer> q = new ArrayDeque<>();
        q.add(x);
        HashMap<Integer, Integer> distances = new HashMap<>();
        boolean[] visited = new boolean[100001];
        distances.put(x, 0);

        if (x == y) {
            System.out.println(0);
            System.exit(0);
        }

        while (!q.isEmpty()) {
            int next = q.poll();

            for(int n : choices(next)) {
                if (n >= 0 && n <= 100000 && !visited[n]) {
                    visited[n] = true;
                    distances.put(n, distances.get(next) + 1);
                    q.add(n);
                }

                if (n == y) {
                    System.out.println(distances.get(y));
                    System.exit(0);
                }
            }
        }
    }
}
