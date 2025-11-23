package Olympiads.L3.USACO;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class USACO2019FebruaryBronzeP2TheGreatRevegetation {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int n = Integer.parseInt(t.nextToken());
        int m = Integer.parseInt(t.nextToken());
        int[] patches = new int[n];
        Map<Integer, ArrayList<Integer>> diff = new HashMap<>();

        for (int i = 0; i < m; i++) {
            StringTokenizer t1 = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(t1.nextToken());
            int b = Integer.parseInt(t1.nextToken());

            if (!diff.containsKey(a - 1)) {
                diff.put(a - 1, new ArrayList<>());
            }
            if (!diff.containsKey(b - 1)) {
                diff.put(b - 1, new ArrayList<>());
            }

            diff.get(a - 1).add(b - 1);
            diff.get(b - 1).add(a - 1);
        }

        int[] types = {1,2,3,4};

        for (int i = 0; i < n; i++) {
            if (diff.containsKey(i)) {
                for (int seed : types) {
                    ArrayList<Integer> avoid = diff.get(i);
                    boolean good = true;

                    for (int j : avoid) {
                        if (patches[j] == seed) {
                            good = false;
                            break;
                        }
                    }

                    if (good) {
                        patches[i] = seed;
                        break;
                    }
                }
            } else {
                patches[i] = 1;
            }
        }

        for (int patch : patches) {
            System.out.print(patch);
        }
    }
}
