package USACOGuide.Graphs;

import java.io.*;
import java.util.*;

public class TheGreatRevegetation {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("revegetate.in"));
        PrintWriter writer = new PrintWriter("revegetate.out");
        StringTokenizer st1 = new StringTokenizer(reader.readLine());
        int N = Integer.parseInt(st1.nextToken());
        int M = Integer.parseInt(st1.nextToken());

        Map<Integer, List<Integer>> adj = new HashMap<>();
        for (int i = 1; i <= N; i++) {
            adj.put(i, new ArrayList<>());
        }

        for (int i = 0; i < M; i++) {
            StringTokenizer st2 = new StringTokenizer(reader.readLine());
            int one = Integer.parseInt(st2.nextToken());
            int two = Integer.parseInt(st2.nextToken());
            adj.get(one).add(two);
            adj.get(two).add(one);
        }

        int[] result = new int[N + 1];
        Arrays.fill(result, 1);

        for (int i = 1; i <= N; i++) {
            List<Integer> adjacent = adj.get(i);
            int[] bad = new int[5];
            for (int j : adjacent) {
                if (j < i) {
                    bad[result[j]] = 1;
                }
            }
            for (int j = 1; j <= bad.length; j++) {
                if (bad[j] == 0) {
                    result[i] = j;
                    break;
                }
            }
        }

        StringBuilder total = new StringBuilder();

        for(int i = 1; i <= N; i++) {
            total.append(result[i]);
        }

        writer.println(total.toString());
        writer.close();
    }
}