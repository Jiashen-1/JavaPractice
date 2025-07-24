package USACOGuide.Graphs;

import java.io.*;
import java.util.*;

public class MilkFactorySolution2 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new FileReader("factory.in"));
        PrintWriter writer = new PrintWriter("factory.out");

        int n = Integer.parseInt(reader.readLine());
        // If a node has no outgoing nodes, then it is a possible end.
        // Since there is at max n - 1 edges, a loop between some nodes is not possible.
        // If there is 2 or more no outgoing nodes, there is no solution.

        int count = 0;
        int latest = -1; // storing the latest node with no outgoing nodes
        ArrayList<Integer>[] data = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            data[i] = new ArrayList<>();
        }

        for (int i = 0; i < n - 1; i++) {
            StringTokenizer d = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(d.nextToken());
            int b = Integer.parseInt(d.nextToken());

            data[a - 1].add(b);
        }

        for (int i = 0; i < data.length; i++) {
            if (data[i].isEmpty()) {
                count++;
                latest = i + 1;
            }
        }

        if (count >= 2){
            writer.println(-1);
        } else {
            writer.println(latest);
        }

        writer.close();
    }
}