import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int N = Integer.parseInt(t.nextToken()), M = Integer.parseInt(t.nextToken());
        HashMap<Integer, ArrayList<int[]>> map = new HashMap<>();
        for (int i = 0; i < M; i++) {
            StringTokenizer t1 = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(t1.nextToken()), b = Integer.parseInt(t1.nextToken()), w =
                    Integer.parseInt(t1.nextToken());
            map.putIfAbsent(a, new ArrayList<>());
            map.putIfAbsent(b, new ArrayList<>());
            map.get(a).add(new int[]{b, w});
            map.get(b).add(new int[]{a, w});
        }

        long[] dis = new long[N + 1];
        Arrays.fill(dis, Long.MAX_VALUE);
        dis[1] = 0;
        PriorityQueue<long[]> q = new PriorityQueue<>(Comparator.comparingLong(a -> a[1]));
        q.add(new long[]{1, 0});

        while (!q.isEmpty()) {
            long[] next = q.poll();
            int next_i = Math.toIntExact(next[0]);
            if (next[1] <= dis[next_i]) {
                for(int[] data : map.get(next_i)) {
                    int i = data[0];
                    int v = data[1];

                    if (dis[next_i] + v < dis[i]) {
                        dis[i] = dis[next_i] + v;
                        q.add(new long[]{i, dis[i]});
                    }
                }
            }
        }
        for (int i = 1; i <= N; i++) {
            if (dis[i] == Long.MAX_VALUE) System.out.println(-1);
            else System.out.println(dis[i]);
        }
    }
}