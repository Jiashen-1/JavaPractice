package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.StringTokenizer;

public class CCC22S2 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int x = Integer.parseInt(reader.readLine());
        HashMap<String, HashSet<String>> same = new HashMap<>();

        for (int i = 0; i < x; i++) {
            StringTokenizer s = new StringTokenizer(reader.readLine());
            String p1 = s.nextToken();
            String p2 = s.nextToken();
            same.putIfAbsent(p1, new HashSet<>());
            same.putIfAbsent(p2, new HashSet<>());
            same.get(p1).add(p2);
            same.get(p2).add(p1);
        }

        int y = Integer.parseInt(reader.readLine());
        HashMap<String, HashSet<String>> diff = new HashMap<>();

        for (int i = 0; i < y; i++) {
            StringTokenizer s = new StringTokenizer(reader.readLine());
            String p1 = s.nextToken();
            String p2 = s.nextToken();
            diff.putIfAbsent(p1, new HashSet<>());
            diff.putIfAbsent(p2, new HashSet<>());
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

            for(String j : same.getOrDefault(p1, new HashSet<>())) {
                if (!(j.equals(p2) || j.equals(p3))) violations++;
            }
            for(String j : same.getOrDefault(p2, new HashSet<>())) {
                if (!(j.equals(p1) || j.equals(p3))) violations++;
            }
            for(String j : same.getOrDefault(p3, new HashSet<>())) {
                if (!(j.equals(p2) || j.equals(p1))) violations++;
            }
            if (diff.getOrDefault(p1, new HashSet<>()).contains(p2)) violations++;
            if (diff.getOrDefault(p1, new HashSet<>()).contains(p3)) violations++;
            if (diff.getOrDefault(p2, new HashSet<>()).contains(p1)) violations++;
            if (diff.getOrDefault(p2, new HashSet<>()).contains(p3)) violations++;
            if (diff.getOrDefault(p3, new HashSet<>()).contains(p2)) violations++;
            if (diff.getOrDefault(p3, new HashSet<>()).contains(p1)) violations++;
        }

        System.out.println(violations / 2);
    }
}
