package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class TheGangsDSU {
    int[] d;
    int N;

    public TheGangsDSU(int n) {
        N = n;
        d = new int[2*n+1];
        for (int i = 0; i < 2*n+1; i++) d[i] = i;
    }

    public int getParent(int x) {
        if (d[x] != x) d[x] = getParent(d[x]);
        return d[x];
    }

    public void union(int a, int b) {
        a = getParent(a);
        b = getParent(b);

        if (a != b) {
            if (a <= N) d[b] = a;
            else d[a] = b;
        }
    }
}

public class TheGangs {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(reader.readLine());
        int M = Integer.parseInt(reader.readLine());
        TheGangsDSU dsu = new TheGangsDSU(N);

        for (int i = 0; i < M; i++) {
            StringTokenizer t = new StringTokenizer(reader.readLine());
            String command = t.nextToken();
            int a = Integer.parseInt(t.nextToken()), b = Integer.parseInt(t.nextToken());

            if (command.equals("F")) {
                dsu.union(a, b);
                //dsu.union(a + N, b + N);
            } else {
                dsu.union(a, b + N);
                dsu.union(a + N, b);
            }
        }

        int count = 0;
        boolean[] vis = new boolean[N + 1];
        for (int i = 1; i <= N; i++) {
            int x = dsu.getParent(i);
            if (!vis[x]) {
                vis[x] = true;
                count++;
            }
        }

        System.out.println(count);
    }
}
