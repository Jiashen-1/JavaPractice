package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.StringTokenizer;

record Triplet(int a, int b, int c) {}
//record Pair(int a, int b) {}

public class CCC24S3 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine());
        int[] ints1 = new int[n];
        int[] ints2 = new int[n];
        ArrayList<Integer> s = new ArrayList<>();
        StringTokenizer a = new StringTokenizer(reader.readLine());
        StringTokenizer b = new StringTokenizer(reader.readLine());

        for (int i = 0; i < n; i++) {
            int x = Integer.parseInt(a.nextToken());
            int y = Integer.parseInt(b.nextToken());
            ints1[i] = x;
            ints2[i] = y;
            if (s.isEmpty() || s.get(s.size() - 1) != y) {
                s.add(y);
            }
        }
        //subsequence
        int next = 0;

        for (int i = 0; i < n; i++) {
            if (next == s.size()) break;

            if (ints1[i] == s.get(next)) {
                next++;
            }
        }
        if (next < s.size()) {
            System.out.println("NO");
        } else {
            System.out.println("YES");

            ArrayList<Triplet> changes = new ArrayList<>();

            int j = 0;

            for (int i = 0; i < n && j < n; i++) {
                if (ints1[i] == ints2[j]) {
                    int start = j;

                    while (j < n && ints1[i] == ints2[j]) {
                        j++;
                    }
                    int end = j - 1;
                    changes.add(new Triplet(start, end, i));
                }
            }
            ArrayList<Pair> left = new ArrayList<>();
            ArrayList<Pair> right = new ArrayList<>();

            for(Triplet t : changes) {
                if (t.c() < t.b()) {
                    right.add(new Pair(t.c(), t.b()));
                }
                if (t.c() > t.a()) {
                    left.add(new Pair(t.a(), t.c()));
                }
            }
            System.out.println(left.size() + right.size());

            for(int i = right.size() - 1; i >= 0; i--) {
                Pair p = right.get(i);
                System.out.println("R " + p.a() + " " + p.b());
            }
            for(Pair i : left) {
                System.out.println("L " + i.a() + " " + i.b());
            }
        }
    }
}