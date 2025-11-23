package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BobsPortalTravel {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer k = new StringTokenizer(reader.readLine());
        int towns = Integer.parseInt(k.nextToken());
        long m = Long.parseLong(k.nextToken());
        boolean[] visited = new boolean[towns + 1];
        visited[1] = true;
        int[] distances = new int[towns + 1];

        int[] portals = new int[towns + 1];
        StringTokenizer t = new StringTokenizer(reader.readLine());

        for (int i = 0; i < towns; i++) {
            portals[i + 1] = Integer.parseInt(t.nextToken());
        }
        int n = 1;

        //finding cycle

        while (m > 0) {
            int next = portals[n];

            if (visited[next]) {
                int cycle = distances[n] - distances[next] + 1;
                //System.out.println(cycle);

                m %= cycle;

                while (m > 0) {
                    n = portals[n];
                    m--;
                }

                break;
            } else {
                visited[next] = true;
                distances[next] = distances[n] + 1;
                n = next;
                m--;
            }
        }
        System.out.println(n);

    }
}
