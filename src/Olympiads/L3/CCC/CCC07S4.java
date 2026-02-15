package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class CCC07S4 {
    static int[] path = new int[10000];
    static int n;
    static ArrayList<Integer>[] adj;

    static int calculate(int point) {
        if (path[point] != 0) return path[point];
        else {
            int sum = 0;
            for(int nextNode : adj[point]) {
                sum += calculate(nextNode);
            }
            path[point] = sum;
        }
        return path[point];
    }

    public static void main(String[] args) throws Exception{
        n = Integer.parseInt(reader.readLine());
        adj = new ArrayList[n + 1];
        for (int i = 0; i <= n; i++) {
            adj[i] = new ArrayList<>();
        }

        path[n] = 1;
        while (true) {
            get();
            int a = g(), b = g();
            if (a == 0 && b == 0) {
                break;
            } else {
                adj[a].add(b);
            }
        }

        System.out.println(calculate(1));
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
}
