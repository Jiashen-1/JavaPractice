package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class CCC25S3PrettyPens {

    public static int[] first_and_second(TreeMap<Integer, Integer> map) {
        int first = map.lastKey();
        int lastVal = map.lastEntry().getValue();
        map.remove(first);
        int second = -1;
        if (!map.isEmpty()) {
            second = map.lastKey();
        }

        map.put(first, lastVal);
        return new int[]{first, second};
    }

    public static void removeFrom(TreeMap<Integer, Integer> map, int num) {
        if (map.containsKey(num)) {
            map.replace(num, map.get(num) - 1);
            if (map.get(num) - 1 == 0) {
                map.remove(num);
            }
        }
    }

    public static void addTo(TreeMap<Integer, Integer> map, int num) {
        if (num != -1) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer line1 = new StringTokenizer(reader.readLine());
        int n = Integer.parseInt(line1.nextToken());
        int m = Integer.parseInt(line1.nextToken());
        int k = Integer.parseInt(line1.nextToken());
        HashMap<Integer, TreeMap<Integer, Integer>> pens = new HashMap<>();
        int[][] pen_data = new int[n][2];

        for (int i = 0; i < n; i++) {
            StringTokenizer t = new StringTokenizer(reader.readLine());
            int c = Integer.parseInt(t.nextToken());
            int p = Integer.parseInt(t.nextToken());

            pen_data[i][1] = p;
            pen_data[i][0] = c;

            if (!pens.containsKey(c)) {
                pens.put(c, new TreeMap<>());
            }
            addTo(pens.get(c), p);
        }

        TreeMap<Integer, Integer> maxValues = new TreeMap<>();
        TreeMap<Integer, Integer> secondMax = new TreeMap<>();
        secondMax.put(0, 1);
        long max = 0;

        //get max
        for (int i : pens.keySet()) {
            int[] first_second = first_and_second(pens.get(i));
            addTo(maxValues, first_second[0]);
            addTo(secondMax, first_second[1]);
            max += first_second[0];
        }

        for (int i = 0; i < k + 1; i++) {
            int min_of_max = maxValues.firstKey();
            int max_of_min = secondMax.lastKey();
            long new_max = Math.max(max, max - min_of_max + max_of_min);
            System.out.println(new_max);
            if (i != k) {

                //get next change
                StringTokenizer change = new StringTokenizer(reader.readLine());
                int a = Integer.parseInt(change.nextToken());
                int b = Integer.parseInt(change.nextToken()) - 1;
                int c = Integer.parseInt(change.nextToken());

                if (a == 1) {
                    // bth pen to colour c
                    max -= pens.get(pen_data[b][0]).lastKey();
                    max -= pens.get(c).lastKey();
                    int[] b_f_s = first_and_second(pens.get(pen_data[b][0]));
                    int[] c_f_s = first_and_second(pens.get(c));
                    removeFrom(maxValues, b_f_s[0]);
                    removeFrom(secondMax, b_f_s[1]);
                    removeFrom(maxValues, c_f_s[0]);
                    removeFrom(secondMax, c_f_s[1]);

                    removeFrom(pens.get(pen_data[b][0]), pen_data[b][1]);
                    addTo(pens.get(c), pen_data[b][1]);

                    b_f_s = first_and_second(pens.get(pen_data[b][0]));
                    c_f_s = first_and_second(pens.get(c));

                    addTo(maxValues, b_f_s[0]);
                    addTo(secondMax, b_f_s[1]);
                    addTo(maxValues, c_f_s[0]);
                    addTo(secondMax, c_f_s[1]);
                    max += b_f_s[0] + c_f_s[0];

                    pen_data[b][0] = c;
                } else {
                    max -= pens.get(pen_data[b][0]).lastKey();
                    int[] b_f_s = first_and_second(pens.get(pen_data[b][0]));
                    removeFrom(maxValues, b_f_s[0]);
                    removeFrom(secondMax, b_f_s[1]);
                    removeFrom(pens.get(pen_data[b][0]), pen_data[b][1]);
                    addTo(pens.get(pen_data[b][0]), c);
                    b_f_s = first_and_second(pens.get(pen_data[b][0]));
                    addTo(maxValues, b_f_s[0]);
                    addTo(secondMax, b_f_s[1]);
                    max += b_f_s[0];
                    pen_data[b][1] = c;
                }
            }
        }
    }
}