package Olympiads.L3;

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

        q.add(a);

        while (!q.isEmpty()) {
            int next = q.poll();
            if (next == b) {
                System.out.println("GO SHAHIR!");

            }
        }
    }
}
