package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class ExamPrepDSU {
    int[] d;
    long[] sum;
    int[] size;

    public ExamPrepDSU(int N) {
        d = new int[N + 1];
        sum = new long[N + 1];
        size = new int[N + 1];

        for(int i = 0; i <= N; i++) d[i] = i;
        Arrays.fill(size, 1);
    }

    public int getParent(int x) {
        if (d[x] != x) d[x] = getParent(d[x]);
        return d[x];
    }

    public void union(int a, int b) {
        a = getParent(a);
        b = getParent(b);

        if (a != b) {
            if (size[b] > size[a]) {
                d[a] = b;
                sum[b] += sum[a];
                size[b] += size[a];
            } else {
                d[b] = a;
                sum[a] += sum[b];
                size[a] += size[b];
            }
        }
    }
}

public class ExamPrep {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int N = Integer.parseInt(t.nextToken()), Q = Integer.parseInt(t.nextToken());
        ExamPrepDSU dsu = new ExamPrepDSU(N);

        StringTokenizer t1 = new StringTokenizer(reader.readLine());
        for (int i = 1; i <= N; i++) {
            dsu.sum[i] = Integer.parseInt(t1.nextToken());
        }

        for (int i = 0; i < Q; i++) {
            StringTokenizer m = new StringTokenizer(reader.readLine());
            int command = Integer.parseInt(m.nextToken());

            if (command == 1) {
               dsu.union(Integer.parseInt(m.nextToken()), Integer.parseInt(m.nextToken()));
            }
            else if (command == 2) {
                System.out.println(dsu.size[dsu.getParent(Integer.parseInt(m.nextToken()))]);
            } else if (command == 3) {
                System.out.println(dsu.sum[dsu.getParent(Integer.parseInt(m.nextToken()))]);
            }
        }
    }
}
