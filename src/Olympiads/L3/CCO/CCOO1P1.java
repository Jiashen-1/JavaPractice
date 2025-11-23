package Olympiads.L3.CCO;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class CCOO1P1 {
    static int gcd(int a, int b) {
        int larger = Math.max(a, b);
        int smaller = Math.min(a, b);

        while (larger != smaller) {
            larger -= smaller;

            int small = Math.min(larger, smaller);
            larger = Math.max(larger, smaller);
            smaller = small;
        }

        return larger;
    }

    static int lcm(int a, int b) {
        return (a*b)/gcd(a, b);
    }

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(reader.readLine());

        while (N != 0) {
            int[] map = new int[N + 1];
            for (int i = 0; i < N; i++) {
                StringTokenizer t = new StringTokenizer(reader.readLine());
                int a = Integer.parseInt(t.nextToken());
                int b = Integer.parseInt(t.nextToken());

                map[a] = b;
            }

            ArrayList<Integer> cycles = new ArrayList<>();
            boolean[] visited = new boolean[N + 1];

            for (int i = 1; i < N + 1; i++) {
                if (!visited[i]) {
                    visited[i] = true;
                    int next = map[i];
                    int cycleLength = 0;

                    do {
                        cycleLength++;
                        next = map[next];
                        visited[next] = true;
                    } while (next != map[i]);

                    cycles.add(cycleLength);
                }
            }

            int l = lcm(cycles.get(0), cycles.get(1));

            for(int i : cycles) {
                l = lcm(l, i);
            }

            System.out.println(l);
            N = Integer.parseInt(reader.readLine());
        }
    }
}
