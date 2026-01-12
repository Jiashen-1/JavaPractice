package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class WOSCDSU {
    int[] d;
    public WOSCDSU(int n) {
        d = new int[n + 1];
        for(int i = 0; i <= n; i++) { d[i] = i; }
    }

    public int getParent(int x) {
        if (d[x] != x) d[x] = getParent(d[x]);
        return d[x];
    }

    public void union(int a, int b){
        a = getParent(a);
        b = getParent(b);

        d[a] = b;
    }
}

public class WorldOfStarCraft {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int N = Integer.parseInt(t.nextToken()), M = Integer.parseInt(t.nextToken()), K =
                Integer.parseInt(t.nextToken());
        String race = reader.readLine();
        WOSCDSU dsu = new WOSCDSU(N);

        for (int i = 0; i < M; i++) {
            StringTokenizer m = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(m.nextToken()), b = Integer.parseInt(m.nextToken());
            if (race.charAt(a - 1) == race.charAt(b - 1)) {
                dsu.union(a, b);
            }
        }

        int count = 0;

        for (int i = 0; i < K; i++) {
            StringTokenizer m = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(m.nextToken()), b = Integer.parseInt(m.nextToken());
            if (dsu.getParent(a) == dsu.getParent(b)) {
                count++;
            }
        }

        System.out.println(count);
    }
}
