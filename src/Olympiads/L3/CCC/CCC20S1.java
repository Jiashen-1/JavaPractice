package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.StringTokenizer;
import java.util.TreeMap;

public class CCC20S1 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        TreeMap<Long, Long> data = new TreeMap<>();
        int n = Integer.parseInt(reader.readLine());

        for (int i = 0; i < n; i++) {
            StringTokenizer t = new StringTokenizer(reader.readLine());
            long a = Long.parseLong(t.nextToken());
            long b = Long.parseLong(t.nextToken());

            data.put(a, b);
        }

        double max = 0;
        Iterator<Long> i = data.keySet().iterator();

        long curr = i.next();

        while (i.hasNext()) {
            long next = i.next();
            double speed = Math.abs((double) (data.get(next) - data.get(curr)) / (next - curr));
            max = Math.max(max, speed);
            curr = next;
        }
        System.out.println(max);
    }
}
