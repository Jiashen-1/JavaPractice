package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class VM7WC163SilverCanShahirevengetthere {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer nmab = new StringTokenizer(reader.readLine());
        int n = Integer.parseInt(nmab.nextToken());
        int m = Integer.parseInt(nmab.nextToken());
        int a = Integer.parseInt(nmab.nextToken());
        int b = Integer.parseInt(nmab.nextToken());
        int[][] houses = new int[n][n];

        Queue<Integer> q = new ArrayDeque<>();

        for (int i = 0; i < m; i++) {
            StringTokenizer x_and_y = new StringTokenizer(reader.readLine());
            int x = Integer.parseInt(x_and_y.nextToken());
            int y = Integer.parseInt(x_and_y.nextToken());

            houses[x - 1][y - 1] = 1;
            houses[y - 1][x - 1] = 1;
        }

        HashSet<Integer> visited = new HashSet<>();

        q.add(a - 1);
        int s = 0;
        while (!q.isEmpty()) {
            int next = q.poll();
            if (next == b - 1) {
                System.out.println("GO SHAHIR!");
                s = 1;
                break;
            } else {
                for (int i = 0; i < n; i++) {
                    if (houses[next][i] == 1) {
                        if (!visited.contains(i)) {
                            visited.add(i);
                            q.add(i);
                        }
                    }
                }
            }
        }

        if (s == 0) {
            System.out.println("NO SHAHIR!");
        }
    }
}
