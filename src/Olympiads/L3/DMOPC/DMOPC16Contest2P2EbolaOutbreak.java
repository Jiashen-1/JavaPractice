package Olympiads.L3.DMOPC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class EbolaOutbreakDSU {
    int[] d;
    int[] sum;
    int diff;
    public EbolaOutbreakDSU(int n) {
        d = new int[n + 1];
        for(int i = 0; i <= n; i++) d[i] = i;
        diff = n;
        sum = new int[n + 1];
        Arrays.fill(sum, 1);
    }

    public int findParent(int x) {
        if (d[x] != x) d[x] = findParent(d[x]);
        return d[x];
    }

    public void union(int a, int b) {
        a = findParent(a);
        b = findParent(b);

        if (a != b) {
            if (a == 1) { d[b] = a; sum[a] += sum[b]; }
            else if (b == 1) { d[a] = b; sum[b] += sum[a]; }
            else { d[b] = a; sum[a] += sum[b]; }

            diff--;
        }
    }
}
public class DMOPC16Contest2P2EbolaOutbreak {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int N = Integer.parseInt(t.nextToken()), M = Integer.parseInt(t.nextToken());
        EbolaOutbreakDSU dsu = new EbolaOutbreakDSU(N);

        for (int i = 0; i < M && dsu.diff > 1; i++) {
            StringTokenizer m = new StringTokenizer(reader.readLine());
            int amount = Integer.parseInt(m.nextToken());

            if (amount > 0) {
                int first = Integer.parseInt(m.nextToken());

                for (int j = 1; j < amount; j++) {
                    dsu.union(first, Integer.parseInt(m.nextToken()));
                }
            }
        }

        StringBuilder e = new StringBuilder();
        int count = dsu.sum[1];

        for (int i = 1; i <= N; i++) {
            if (dsu.findParent(i) == 1) e.append(i).append(" ");
        }

        System.out.println(count);
        System.out.println(e.toString().strip());
    }
}
