package Olympiads.L3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class ItItATree {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        Map<Integer, Integer> tree = new HashMap<>();
        ArrayList<Integer> nodes = new ArrayList<>();
        int edge_count = 0;
        boolean is = true;

        for (int i = 0; i < 4; i++) {
            StringTokenizer data = new StringTokenizer(reader.readLine());
            for (int j = 0; j < 4; j++) {
                // j = x, i = y
                int val = Integer.parseInt(data.nextToken());

                if (val == 1) {
                    edge_count++;

                }
            }

            if (!is) break;
        }

        edge_count /= 2;

        System.out.println(is ? "Yes" : "No");
    }
}
