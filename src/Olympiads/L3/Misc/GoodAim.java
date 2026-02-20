package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Comparator;
import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.StringTokenizer;
//https://dmoj.ca/problem/goodf

public class GoodAim {
    static HashMap<Integer, HashMap<String, Long>> pSum;

    static int simplify(int a, int b){
        while (Math.min(a, b) != 0) {
            int max = Math.max(a, b);
            int min = Math.min(a, b);
            a = max % min;
            b = min;
        }
        return Math.max(a, b);
    }

    public static void main(String[] args) throws Exception {
        get();
        int N = g(), Q = g(), X = g(), Y = g();
        pSum = new HashMap<>();
        pSum.put(1, new HashMap<>());
        pSum.put(0, new HashMap<>());

        PriorityQueue<long[]> teams = new PriorityQueue<>(
                Comparator.comparingLong(a -> {
                    long deltaX = a[0] - X;
                    long deltaY = a[1] - Y;
                    return deltaX * deltaX + deltaY * deltaY;
                })
        );
        for (int i = 1; i <= N; i++) {
            get();
            long x = g(), y = g(), t = g();
            teams.add(new long[]{x, y, t, i});
        }
        long[] data = new long[N + 1];

        while (!teams.isEmpty()) {
            long[] next = teams.poll();
            int x = (int) next[0], y = (int) next[1], t = (int) next[2];
            int deltaX = x - X;
            int deltaY = y - Y;
            int gcd;
            String slope;

            if (deltaX != 0) {
                gcd = simplify(Math.abs(deltaY), Math.abs(deltaX));
                deltaX /= gcd;
                deltaY /= gcd;
                slope = deltaY + " " + deltaX;
            } else slope = "0";

            int direction;

            if (deltaX == 0) direction = deltaY > 0 ? 1 : 0;
            else direction = deltaX > 0 ? 1 : 0;

            HashMap<String, Long> h = pSum.get(direction);
            long total = 0;
            if (h.containsKey(slope)) {
                long prev = h.get(slope);
                h.put(slope, prev + t);
                total += prev + t;
            } else {
                h.put(slope, (long) t);
                total += t;
            }
            data[(int) next[3]] = total;
        }

        for (int i = 0; i < Q; i++) {
            int q = Integer.parseInt(reader.readLine());
            System.out.println(data[q]);
        }
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
}
