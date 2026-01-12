package Olympiads.L3.USACO;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class MVDSU {
    int[] d;

    public MVDSU(int n) {
        d = new int[n + 1];
        for(int i = 0; i <= n; i++) d[i] = i;
    }

    public int getParent(int x) {
        if (d[x] != x) d[x] = getParent(d[x]);
        return d[x];
    }

    public void union(int a, int b){
        a = getParent(a);
        b = getParent(b);

        if (a != b) {
            d[a] = b;
        }
    }
}

public class USACO2019DecemberSilverP3MilkVisits {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int N = Integer.parseInt(t.nextToken()), M = Integer.parseInt(t.nextToken());
        MVDSU dsuH = new MVDSU(N);
        MVDSU dsuG = new MVDSU(N);
        String n = reader.readLine();

        for (int i = 0; i < N - 1; i++) {
            StringTokenizer ab = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(ab.nextToken()), b = Integer.parseInt(ab.nextToken());
            
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < M; i++) {
            StringTokenizer ab = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(ab.nextToken()), b = Integer.parseInt(ab.nextToken());
            String c = ab.nextToken();

        }
    }
}
