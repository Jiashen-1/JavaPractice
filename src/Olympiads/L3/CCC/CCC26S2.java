package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class CCC26S2 {
    public static void main(String[] args) throws Exception {
        int N = Integer.parseInt(reader.readLine());
        int L = Integer.parseInt(reader.readLine());
        int Q = Integer.parseInt(reader.readLine());
        int[] pref = new int[N + 1];
        for (int i = 0; i < L; i++) {
            get();
            int pos = g(), range = g();
            int left = Math.max(1, pos - range);
            int right = Math.min(N + 1, pos + range + 1);
            pref[left]++;
            if (right <= N)
                pref[right]--;
        }
        for (int i = 1; i <= N; i++) {
            pref[i] = pref[i - 1] + pref[i];
        }

        for (int i = 0; i < Q; i++) {
            int n = Integer.parseInt(reader.readLine());
            System.out.println(pref[n] >= 1 ? "Y" : "N");
        }
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
    static int p() throws Exception { return Integer.parseInt(reader.readLine()); }
}
