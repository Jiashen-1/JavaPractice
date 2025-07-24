package USACOGuide.Graphs;

import java.io.*;
import java.util.*;

public class MilkFactorySolution1 {

    private static final Map<Integer, ArrayList<Integer>> connections = new HashMap<>();
    private static boolean[] visited;

    public static boolean a_to_b_possible(int a, int b) {
        if (a == b) {
            return true;
        } else {
            //looping through all the adjacent nodes
            for (int i : connections.get(a)) {
                if (!visited[i]) {
                    visited[i] = true;
                    boolean result = a_to_b_possible(i, b);

                    if (result) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    public static void main(String[] args) throws IOException {
        PrintWriter writer = new PrintWriter("factory.out");

        int n = p(r());

        for (int i = 0; i < n; i++) {
            connections.put(i + 1, new ArrayList<>());
        }

        for (int i = 0; i < n - 1; i++) {
            StringTokenizer d = s(r());
            int a = p(d.nextToken());
            int b = p(d.nextToken());

            connections.get(a).add(b);
        }

        //just a big recursive loop dfs
        for (int i = 1; i <= n; i++) {
            boolean good = true;

            for (int j = 1; j <= n; j++) {

                if (j != i) {
                    visited = new boolean[n + 1];
                    boolean visitable = a_to_b_possible(j, i);

                    if (!visitable) {
                        good = false;
                        break;
                    }
                }

            }

            if (good) {
                writer.println(i);
                writer.close();
                return;
            }
        }

        writer.println(-1);
        writer.close();
    }

    static BufferedReader reader;

    static {
        try {
            reader = new BufferedReader(new FileReader("factory.in"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public MilkFactorySolution1() throws Exception {}

    public static String r() throws IOException { // quick read
        return reader.readLine();
    }

    public static int p(String n) { // quick parse
        return Integer.parseInt(n);
    }

    public static StringTokenizer s(String a) { // quick tokenize
        return new StringTokenizer(a);
    }
}