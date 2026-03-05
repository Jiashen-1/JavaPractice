package Olympiads.L3.USACO;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class DecliningInvitations {
    public static void main(String[] args) throws Exception {
        get();
        int N = g(), C = g();
        int[] f = new int[C + 1];

        get();
        for (int i = 1; i <= C; i++) f[i] = g();

        get();
        int[] p = new int[N];
        for (int i = 0; i < N; i++) p[i] = g();

        PriorityQueue<Integer>[] criteria = new PriorityQueue[C + 1];
        for(int i = 0; i <= C; i++) criteria[i] = new PriorityQueue<>();

        for (int i = 1; i <= N; i++) {
            get();
            int criterion = g();
            for (int j = 0; j < criterion; j++) criteria[g()].add(i);
        }

        int[] added = new int[N + 1];
        Arrays.fill(added, -1);
        boolean[] removed = new boolean[N + 1];
        long sum = 0;

        for (int i = 1; i <= C; i++) {
            int maxEntry = f[i];
            PriorityQueue<Integer> q = criteria[i];
            while (maxEntry > 0 && !q.isEmpty()) {
                int next = q.poll();
                if (added[next] == -1) { added[next] = i; sum += next; maxEntry--; }
            }
        }

        for (int i : p) {
            System.out.println(sum);
            removed[i] = true;
            int locAdded = added[i];

            if (locAdded != -1) {
                sum -= i;
                PriorityQueue<Integer> q = criteria[locAdded];

                while (!q.isEmpty()) {
                    int next = q.poll();
                    if (!removed[next]) {
                        if (added[next] == -1) {
                            sum += next;
                            added[next] = locAdded;
                            break;
                        } else {
                            int old = added[next];
                            if (old > locAdded) {
                                added[next] = locAdded;
                                q = criteria[old];
                                locAdded = old;
                            }
                        }
                    }
                }
            }
        }
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
    static int p() throws Exception { return Integer.parseInt(reader.readLine()); }
}
