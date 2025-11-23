package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class CCC07S3 {
    static int[] heeloworld;

    static int calc(int p1, int p2) {
        boolean cycle = false;
        boolean[] visited = new boolean[10000];
        int[] distances = new int[10000];
        visited[p1] = true;
        int n = p1;

        while (heeloworld[n] != 0) {
            int next = heeloworld[n];

            if (!visited[next]) {
                visited[next] = true;
                distances[next] = distances[n] + 1;
                n = next;
            } else {
                cycle = true;
                break;
            }
        }

        if (cycle) {
            if (distances[p2] != 0) {
                return distances[p2] - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine());
        heeloworld = new int[10000];

        for (int i = 0; i < n; i++) {
            StringTokenizer t = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(t.nextToken());
            int b = Integer.parseInt(t.nextToken());
            heeloworld[a] = b;
        }

        StringTokenizer t = new StringTokenizer(reader.readLine());
        int a = Integer.parseInt(t.nextToken());
        int b = Integer.parseInt(t.nextToken());

        while (a != 0 && b != 0) {
            int result = calc(a, b);
            if (result == -1) {
                System.out.println("No");
            } else {
                System.out.println("Yes " + result);
            }
            t = new StringTokenizer(reader.readLine());
            a = Integer.parseInt(t.nextToken());
            b = Integer.parseInt(t.nextToken());
        }
    }
}
