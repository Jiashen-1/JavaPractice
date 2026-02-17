import java.io.*;
import java.util.*;

public class Main {
    static int n, m;

    public static void main(String[] args) throws Exception {
        get();
        n = g(); m = g();
        ArrayList<int[]>[] adj = new ArrayList[n + 1];
        for (int i = 0; i <= n; i++) {
            adj[i] = new ArrayList<>();
        }
        for (int i = 0; i < m; i++) {
            get();
            int a = g(), b = g(), c = g();
            adj[a].add(new int[]{b, c});
            adj[b].add(new int[]{a, c});
        }

        PriorityQueue<int[]> q = new PriorityQueue<>(Comparator.comparing(a -> a[1]));
        q.add(new int[]{1, 0});
        int[] dis = new int[n + 1];
        Arrays.fill(dis, Integer.MAX_VALUE);
        dis[1] = 0;
        boolean[] inMST = new boolean[n + 1];
        long count = 0;
        int amount = 0;
        while (!q.isEmpty()) {
            int[] next = q.poll();
            int node = next[0];
            long distance = next[1];
            if (inMST[node]) continue;
            inMST[node] = true;
            amount++;
            count += distance;
            for(int[] i : adj[node]) {
                int target = i[0];
                int weight = i[1];
                if (weight < dis[target] && !inMST[target]) {
                    dis[target] = weight;
                    q.add(new int[]{target, weight});
                }
            }
        }
        if (amount == n) {
            System.out.println(count);
        } else System.out.println("IMPOSSIBLE");

    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
}
