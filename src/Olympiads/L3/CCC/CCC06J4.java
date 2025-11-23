package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class CCC06J4 {
    static TreeSet<Integer>[] p;
    static int[] inDegree;

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        inDegree = new int[100000];
        p = new TreeSet[100000];
        for (int i = 0; i < 100000; i++) {
            p[i] = new TreeSet<>();
        }

        p[1].add(7);
        p[1].add(4);
        p[2].add(1);
        p[3].add(4);
        p[3].add(5);
        inDegree[1] = 1;
        inDegree[4] = 2;
        inDegree[5] = 1;
        inDegree[7] = 1;
        boolean[] tasks = new boolean[100000];
        tasks[1] = true;
        tasks[2] = true;
        tasks[3] = true;
        tasks[4] = true;
        tasks[5] = true;
        tasks[6] = true;
        tasks[7] = true;
        int totalTasks = 7;

        int x = Integer.parseInt(reader.readLine());
        int y = Integer.parseInt(reader.readLine());

        while (x != 0 || y != 0) {
            p[x].add(y);
            inDegree[y]++;

            if (!tasks[x]) {
                tasks[x] = true;
                totalTasks++;
            }
            if (!tasks[y]) {
                tasks[y] = true;
                totalTasks++;
            }

            x = Integer.parseInt(reader.readLine());
            y = Integer.parseInt(reader.readLine());
        }
        Queue<Integer> q = new PriorityQueue<>();
        ArrayList<Integer> order = new ArrayList<>();

        for (int i = 0; i < 100000; i++) {
            if (inDegree[i] == 0 && tasks[i]) {
                q.add(i);
            }
        }

        while (!q.isEmpty()) {
            int next = q.poll();
            order.add(next);
            for (int i : p[next]) {
                inDegree[i] -= 1;
                if (inDegree[i] == 0) q.add(i);
            }
        }

        StringBuilder s = new StringBuilder();
        for (Integer integer : order) {
            s.append(integer).append(" ");
        }
        if (order.size() != totalTasks) System.out.println("Cannot complete these tasks. Going to bed.");
        else System.out.println(s.toString().strip());
    }
}
