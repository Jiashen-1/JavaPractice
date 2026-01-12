package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class UTSOpen18P3Restaurants {
    static BufferedReader reader;
    static StringTokenizer t;

    public static void main(String[] args) throws Exception {
        reader = new BufferedReader(new InputStreamReader(System.in));
        t = new StringTokenizer(reader.readLine());
        int N = get(), T = get(), K = get(), V = get();

        boolean[] restos = new boolean[N + 1];
        for (int i = 0; i < V; i++) restos[Integer.parseInt(reader.readLine())] = true;
        Deque<Integer> q = new ArrayDeque<>();
        int num = 0;
        for (int i = 1; i <= T; i++) {
            if (restos[i]) {
                num++;
            } else q.add(i);
        }

        int adjustment = Math.max(0, K - num);

        for (int i = 1; num < K; i++) {
            int next = q.pollLast();
            restos[next] = true;
            num++;
        }

        for (int i = T + 1; i <= N; i++) {
            if (restos[i]) num++;
            else q.add(i);
            if (!q.isEmpty()) {
                if (q.peekFirst() == i - T) q.remove(0);
            }
            if (restos[i - T]) num--;

            adjustment = Math.max(adjustment, adjustment + (K - num));

            for (int j = 1; num < K; j++) {
                int next = q.pollLast();
                restos[next] = true;
                num++;
            }
        }

        System.out.println(adjustment);
    }
    static int get() {
        return Integer.parseInt(t.nextToken());
    }
}
