package Olympiads.L3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.StringTokenizer;

public class FindAllCycles {
    public static void main(String[] args) throws Exception{
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine());
        int[] p = new int[n + 1];
        ArrayList<int[]> cycles = new ArrayList<>();
        StringTokenizer t = new StringTokenizer(reader.readLine());
        for (int i = 1; i <= n; i++) {
            p[i] = Integer.parseInt(t.nextToken());
        }

        int[] visited = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            if (visited[i] == 0) {
                ArrayList<Integer> g = new ArrayList<>();
                g.add(i);
                visited[i] = 1;
                int next = p[i];

                while (visited[next] == 0) {
                    visited[next] = 1;
                    g.add(next);
                    next = p[next];
                }

                if (visited[next] == 1) {
                    int[] min = {Integer.MAX_VALUE, -1};
                    ArrayList<Integer> val = new ArrayList<>();
                    int back = next;

                    do {
                        val.add(next);
                        if (next < min[0]) {
                            min[0] = next;
                            min[1] = val.size() - 1;
                        }
                        next = p[next];
                    } while (next != back);

                    int[] fin = new int[val.size()];
                    int k = 0;
                    for (int j = min[1]; j < val.size(); j++) {
                        fin[k] = val.get(j);
                        k++;
                    }
                    for (int j = 0; j < min[1]; j++) {
                        fin[k] = val.get(j);
                        k++;
                    }

                    cycles.add(fin);
                }

                for(int k : g) {
                    visited[k] = 2;
                }
            }
        }

        System.out.println(cycles.size());
        cycles.sort(new Comparator<int[]>() {
            @Override
            public int compare(int[] ints, int[] t1) {
                return Integer.compare(ints[0], t1[0]);
            }
        });
        for (int[] k : cycles) {
            StringBuilder d = new StringBuilder();
            for(int j : k) {
                d.append(j).append(" ");
            }
            System.out.println(d.toString().strip());
        }
    }
}
