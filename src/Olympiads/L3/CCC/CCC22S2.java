package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.StringTokenizer;

public class CCC22S2 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int x = Integer.parseInt(reader.readLine());
        HashMap<String, ArrayList<String>> same = new HashMap<>();

        for (int i = 0; i < x; i++) {
            StringTokenizer s = new StringTokenizer(reader.readLine());
            String p1 = s.nextToken();
            String p2 = s.nextToken();
            same.putIfAbsent(p1, new ArrayList<>());
            same.putIfAbsent(p2, new ArrayList<>());
            same.get(p1).add(p2);
            same.get(p2).add(p1);
        }

        int y = Integer.parseInt(reader.readLine());
        HashMap<String, ArrayList<String>> diff = new HashMap<>();

        for (int i = 0; i < y; i++) {
            StringTokenizer s = new StringTokenizer(reader.readLine());
            String p1 = s.nextToken();
            String p2 = s.nextToken();
            diff.putIfAbsent(p1, new ArrayList<>());
            diff.putIfAbsent(p2, new ArrayList<>());
            diff.get(p1).add(p2);
            diff.get(p2).add(p1);
        }

        int g = Integer.parseInt(reader.readLine());
        int violations = 0;

        for (int i = 0; i < g; i++) {
            StringTokenizer s = new StringTokenizer(reader.readLine());
            String p1 = s.nextToken();
            String p2 = s.nextToken();
            String p3 = s.nextToken();

            for (String p : same.getOrDefault(p1, new ArrayList<>())) {
                if (!(p.equals(p2) || p.equals(p3))) {
                    violations++;
                }
            }

            for (String p : diff.getOrDefault(p1, new ArrayList<>())) {
                if (p.equals(p2) || p.equals(p3)) {
                    violations++;
                }
            }

            for (String p : same.getOrDefault(p2, new ArrayList<>())) {
                if (!(p.equals(p1) || p.equals(p3))) {
                    violations++;
                }
            }

            for (String p : diff.getOrDefault(p2, new ArrayList<>())) {
                if (p.equals(p1) || p.equals(p3)) {
                    violations++;
                }
            }

            for (String p : same.getOrDefault(p3, new ArrayList<>())) {
                if (!(p.equals(p2) || p.equals(p1))) {
                    violations++;
                }
            }

            for (String p : diff.getOrDefault(p3, new ArrayList<>())) {
                if (p.equals(p2) || p.equals(p1)) {
                    violations++;
                }
            }
        }

        System.out.println(violations / 2);
    }
}
