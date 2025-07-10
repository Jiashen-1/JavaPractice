package USACOGuide.GreedyAlgorithms;

import java.io.*;
import java.util.StringTokenizer;

public class WatchingMooloo {
    public static void main(String[] args) throws IOException {
        //PrintWriter writer = new PrintWriter("breedflip.out");
        StringTokenizer nk = s(r());
        int n = p(nk.nextToken());
        long k = Long.parseLong(nk.nextToken());
        StringTokenizer idk = s(r());

        long[] d = new long[n];

        for (int i = 0; i < n; i++) {
            d[i] = Long.parseLong(idk.nextToken());
        }

        long total = 0;

        for (int i = 0; i < n; i++) {
            long cost = k + 1;
            for (int j = i + 1; j < n; j++) {
                if (d[j] <= d[i] + k) {
                    cost += d[j] - d[i]; // worth it
                    i = j;
                } else {
                    i = j - 1;
                    break;
                }
            }
            total += cost;
        }

        System.out.println(total);
    }

    static BufferedReader reader;

    static {
        try {
            reader = new BufferedReader(new InputStreamReader(System.in));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public WatchingMooloo() throws Exception {}

    public static String r() throws IOException { // quick read
        return reader.readLine();
    }

    public static int p(String n) { // quick parse
        return Integer.parseInt(n);
    }

    public static StringTokenizer s(String a) { // quick tokenize
        return new StringTokenizer(a);
    }
}