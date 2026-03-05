package Olympiads.L3.USACO;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class PurchasingMilk {
    public static void main(String[] args) throws Exception {
        get();
        int N = g(), Q = g();
        int[] buckets = new int[N];
        int[] suffix = new int[N];

        get();
        buckets[0] = g();
        for (int i = 1; i < N; i++) {
            int prev = buckets[i - 1] * 2;
            int coin = g();
            if (prev > buckets[i - 1]) {
                buckets[i] = Math.min(coin, prev);
            } else buckets[i] = coin;
        }

        suffix[N - 1] = buckets[N - 1];
        for (int i = N - 2; i >= 0; i--) {
            suffix[i] = Math.min(suffix[i + 1], buckets[i]);
            buckets[i] = Math.min(buckets[i], buckets[i + 1]);
        }

        for (int i = 0; i < Q; i++) {
            int x = Integer.parseInt(reader.readLine());
            long curr = 0;
            int start = 31 - Integer.numberOfLeadingZeros(x);
            long[] suffixSum = new long[start + 1];
            for (int j = start; j >= 0; j--) {
                if (x <= 0) { suffixSum[j] = curr; continue; }
                if (j >= N) continue;

                int change = (1 << j);
                int cost = buckets[j];
                int countX = x / change;
                long additional = (long) countX * cost;

                curr += additional;
                x -= change * countX;

                suffixSum[j] = curr;
            }
            long currMin = curr;
            for (int j = 0; j <= start; j++)
                if (j < N)
                    currMin = Math.min(currMin, suffixSum[j] + buckets[j]);

            if (start + 1 < N) currMin = Math.min(currMin, suffix[start + 1]);
            System.out.println(currMin);
        }
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
    static int p() throws Exception { return Integer.parseInt(reader.readLine()); }
}