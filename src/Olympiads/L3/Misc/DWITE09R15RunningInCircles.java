package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class DWITE09R15RunningInCircles {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        for (int temp = 0; temp < 5; temp++) {
            int nodes = Integer.parseInt(reader.readLine());
            int[] distances = new int[101];
            boolean[] visited = new boolean[101];
            int[] nexts = new int[101];

            for (int i = 0; i < nodes; i++) {
                StringTokenizer ab = new StringTokenizer(reader.readLine());
                int one = Integer.parseInt(ab.nextToken());
                int two = Integer.parseInt(ab.nextToken());
                nexts[one] = two;
            }

            int n = 1;

            while (true) {
                int next = nexts[n];

                if (visited[next]) {
                    if (next == n) {
                        System.out.println(1);
                    } else {
                        System.out.println(distances[n] - distances[next] + 1);
                    }
                    break;
                }

                distances[next] = distances[n] + 1;
                visited[next] = true;
                n = next;
            }
        }
    }
}
