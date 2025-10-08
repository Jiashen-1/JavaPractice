package Olympiads.L3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class CCC07S3 {
    static int[] heeloworld;

    public int calc(int p1, int p2) {
        boolean cycle = false;
        int a = -1;
        boolean[] visited = new boolean[10000];
        int[] distances = new int[10000];
        visited[p1] = true;
        int n = p1;

        while (heeloworld[n] != 0) {
            int next = heeloworld[n];

            if (next == p1) {
                cycle = true;
                a = distances[n];
                break;
            }

            distances[next] = distances[n] + 1;
            n = next;
        }

        if (cycle) {
            if (heeloworld[p2] != 0) {
                return a;
            }

        }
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

        }
    }
}
