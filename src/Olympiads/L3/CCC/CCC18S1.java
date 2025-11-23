package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;

public class CCC18S1 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(reader.readLine());
        ArrayList<Double> q = new ArrayList<>();

        for (int i = 0; i < N; i++) q.add(Double.parseDouble(reader.readLine()));
        q.sort(Comparator.naturalOrder());

        double min = Double.MAX_VALUE;

        for (int i = 1; i < N - 1; i++) {
            double length = (q.get(i + 1) - q.get(i)) / 2 + (q.get(i) - q.get(i - 1)) / 2;
            //System.out.println(q.get(i) + " " + length);
            min = Math.min(min, length);
        }

        System.out.printf("%.1f", min);
    }
}
