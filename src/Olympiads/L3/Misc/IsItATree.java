package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class IsItATree {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int[] tree_data = new int[4];
        int edge_count = 0;

        for (int i = 0; i < 4; i++) {
            StringTokenizer data = new StringTokenizer(reader.readLine());
            for (int j = 0; j < 4; j++) {
                // j = x, i = y
                int val = Integer.parseInt(data.nextToken());

                if (val == 1) {
                    edge_count++;
                    tree_data[i]++;
                    tree_data[j]++;
                }
            }
        }

        edge_count /= 2;

        System.out.println(
                (edge_count == 3 &&
                        tree_data[0] >= 1 &&
                        tree_data[1] >= 1 &&
                        tree_data[2] >= 1 &&
                        tree_data[3] >= 1) ?
                "Yes" : "No");
    }
}
