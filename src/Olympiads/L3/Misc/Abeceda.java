package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Queue;

public class Abeceda {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(reader.readLine());

        int[] inDeg = new int[26];
        HashSet<Integer>[] graph = new HashSet[26];
        for(int i = 0; i < 26; i++) { graph[i] = new HashSet<>(); }
        boolean[] contains = new boolean[26];
        int lCount = 0;
        String[] words = new String[N];
        for(int i = 0; i < N; i++) {
            words[i] = reader.readLine();
            for (int j = 0; j < words[i].length(); j++) contains[words[i].charAt(j) - 'a'] = true;
        }
        for(boolean a : contains) if (a) lCount++;

        for(int i = 0; i < N - 1; i++) {
            String w1 = words[i];
            String w2 = words[i + 1];
            int currChar = 0;

            while (currChar < w1.length() && currChar < w2.length() && w1.charAt(currChar) == w2.charAt(currChar)) {
                currChar++;
            }

            if (currChar == w2.length() && currChar < w1.length()) {
                System.out.println("!");
                return;
            }

            if (currChar < w1.length() && currChar < w2.length()) {
                int a = w1.charAt(currChar) - 'a';
                int b = w2.charAt(currChar) - 'a';
                if (!graph[a].contains(b)) inDeg[b]++;
                graph[a].add(b);
            }
        }

        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < 26; i++) { if (inDeg[i] == 0 && contains[i]) q.add(i); }
        ArrayList<Integer> order = new ArrayList<>();
        boolean a_ = false;
        while (!q.isEmpty()) {
            if (q.size() > 1) {
                a_ = true;
            }
            int next = q.poll();
            order.add(next);

            for(int i : graph[next]) {
                if (--inDeg[i] == 0 && contains[i]) {
                    q.add(i);
                }
            }
        }

        if (order.size() != lCount) { System.out.println("!"); return; }
        if (a_) {
            System.out.println("?");
            return;
        }
        StringBuilder t = new StringBuilder();
        for (int i = 0; i < order.size(); i++) {
            if (contains[order.get(i)]) {
                t.append((char) (order.get(i) + 'a'));
            };
        }

        System.out.println(t.toString());
    }
}
