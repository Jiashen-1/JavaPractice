package Olympiads.L3.DMOPC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class DMOPC14ExamTimeP4ExamDelay {
    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static int V, E;

    static int rl() throws Exception { return Integer.parseInt(reader.readLine()); }
    static int g(StringTokenizer t) { return Integer.parseInt(t.nextToken()); }

    public static void main(String[] args) throws Exception {
        V = rl(); E = rl(); ArrayList<int[]>[] map = new ArrayList[V + 1];
        for(int i = 0; i <= V; i++) { map[i] = new ArrayList<>(); }
        for (int i = 0; i < E; i++) {
            StringTokenizer t = new StringTokenizer(reader.readLine());
            int m = g(t), n = g(t), d = g(t), s = g(t);
            map[m].add(new int[]{n, d, s}); map[n].add(new int[]{m, d, s});
        }

        double[] dis = new double[V + 1]; Arrays.fill(dis, Integer.MAX_VALUE); dis[1] = 0;
        Comparator<double[]> c = Comparator.comparingDouble((double[] a) -> a[1]).thenComparing(a -> a[2]);
        PriorityQueue<double[]> q = new PriorityQueue<>(c); q.add(new double[]{1,0,0,0});

        while (!q.isEmpty()) {
            double[] n = q.poll();
            double m = n[0], d = n[1], t = n[2];
            int mi = (int) m;
            if (d > dis[mi]) continue;

            if (mi == V) {
                System.out.println((int) t);
                System.out.println((int) Math.round(n[3] * 60 - d * 60));
                break;
            };

            for(int[] i : map[mi]) {
                double val = d + ((double) i[1] / i[2]);
                double delay = n[3] + ((double) i[1] / (i[2] * 0.75));

                if (val < dis[i[0]]) {
                    dis[i[0]] = val;
                    q.add(new double[]{i[0], val, t + 1, delay});
                }
            }
        }
    }
}
