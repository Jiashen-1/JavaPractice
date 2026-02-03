package Olympiads.L3.USACO;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.StringTokenizer;

public class COWSplits {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int T = Integer.parseInt(t.nextToken()), k = Integer.parseInt(t.nextToken());

        HashMap<String, HashMap<String, int[]>> mapping = new HashMap<>();
        mapping.put("COW", new HashMap<>());
        mapping.put("OWC", new HashMap<>());
        mapping.put("WCO", new HashMap<>());
        HashMap<String, int[]> cow = mapping.get("COW"), owc = mapping.get("OWC"), wco = mapping.get("WCO");
        cow.put("OWC", new int[]{0, 2}); cow.put("WCO", new int[]{2, 0});
        owc.put("COW", new int[]{2, 0}); owc.put("WCO", new int[]{0, 2});
        wco.put("COW", new int[]{0, 2}); wco.put("OWC", new int[]{2, 0});

        for (int i = 0; i < T; i++) {
            int N = Integer.parseInt(reader.readLine());
            String s = reader.readLine();
            String firstHalf = s.substring(0, s.length() / 2);
            String secondHalf = s.substring(s.length() / 2);
            if (N % 2 != 0) { System.out.println(-1); continue; }

            if (firstHalf.equals(secondHalf)) {
                System.out.println(1);
                System.out.println("1 ".repeat(N*3).strip());
                continue;
            }
            boolean[] a = new boolean[N*3];

            for (int j = 0; j < firstHalf.length(); j+=3) {
                String one = firstHalf.substring(j, j + 3);
                String two = secondHalf.substring(j, j + 3);
                if (mapping.get(one).containsKey(two)) {
                    int[] data = mapping.get(one).get(two);
                    a[j + data[0]] = true;
                    a[j + data[1] + s.length() / 2] = true;
                }
            }
            System.out.println(2);
            StringBuilder sb = new StringBuilder();
            for(boolean b : a) {
                if (b) sb.append(2).append(" ");
                else sb.append(1).append(" ");
            }
            System.out.println(sb.toString().strip());
        }
    }
}
