package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class CCC18J5 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine());
        ArrayList<Integer>[] m = new ArrayList[n + 1];

        for (int i = 0; i < n + 1; i++) {
            m[i] = new ArrayList<>();
        }

        for (int i = 1; i < n + 1; i++) {
            StringTokenizer nums = new StringTokenizer(reader.readLine());
            int first = Integer.parseInt(nums.nextToken());

            if (first == 0) {
                m[i].add(0);
                continue;
            }

            while (nums.hasMoreTokens()) {
                int next = Integer.parseInt(nums.nextToken());
                m[i].add(next);
            }
        }

        Queue<Integer> a = new ArrayDeque<>();
        a.add(1);
        Set<Integer> visited = new HashSet<>();
        ArrayList<Integer> ends = new ArrayList<>();
        int[] distances = new int[n + 1];
        visited.add(1);

        if (m[1].get(0) == 0) {
            ends.add(1);
        }

        while (!a.isEmpty()) {
            int next = a.poll();

            for (int page : m[next]) {
                if (!visited.contains(page)) {
                    distances[page] = distances[next] + 1;
                    visited.add(page);

                    if (page != 0) {
                        a.add(page);
                    } else {
                        ends.add(page);
                    }
                    //System.out.println(visited);
                }
            }
        }

        if (visited.size() - 1 >= n) {
            System.out.println("Y");
        } else {
            System.out.println("N");
        }

        int shortest = Integer.MAX_VALUE;

        for (int i : ends) {
            if (distances[i] < shortest) {
                shortest = distances[i];
            }
        }

        System.out.println(shortest);
    }
}
