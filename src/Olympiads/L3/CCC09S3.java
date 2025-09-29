package Olympiads.L3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.Buffer;
import java.util.*;

public class CCC09S3 {
    static void add_friend(int a, int b, HashMap<Integer, HashSet<Integer>> d) {
        if (!d.containsKey(a)) d.put(a, new HashSet<>());
        if (!d.containsKey(b)) d.put(b, new HashSet<>());
        d.get(a).add(b);
        d.get(b).add(a);
    }

    static void remove_friend(int a, int b, HashMap<Integer, HashSet<Integer>> d) {
        d.get(a).remove(b);
        d.get(b).remove(a);
    }

    static int count_friend(int a, HashMap<Integer, HashSet<Integer>> d) {
        return d.get(a).size();
    }

    static int f_of_f(int a, HashMap<Integer, HashSet<Integer>> d) {
        Queue<Integer> q = new ArrayDeque<>();
        HashSet<Integer> v = new HashSet<>();
        int count = 0;
        v.add(a);

        for (int i : d.get(a)) {
            q.add(i);
            v.add(i);
        }

        while (!q.isEmpty()) {
            int next = q.poll();
            for (int i : d.get(next)) {
                if (!v.contains(i)) {
                    count++;
                    v.add(i);
                }
            }
        }

        return count;
    }

    static int d_of_s(int a, int b, HashMap<Integer, HashSet<Integer>> d) {
        int[] distance = new int[50];
        Queue<Integer> q = new ArrayDeque<>();
        HashSet<Integer> v = new HashSet<>();
        q.add(a);

        while (!q.isEmpty()) {
            int next = q.poll();

            if (next == b) {
                return distance[next];
            }

            for (int i : d.get(next)) {
                if (!v.contains(i)) {
                    distance[i] = distance[next] + 1;
                    v.add(i);
                    q.add(i);
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) throws Exception {
        int[][] paths = {
                {5},
                {5},
                {3, 4, 5, 14},
                {4, 2, 5},
                {5, 3, 2},
                {4, 3, 2, 6, 0, 1},
                {5, 7},
                {6, 8},
                {7, 9, 11},
                {8, 10},
                {9, 11},
                {12, 10, 8},
                {11, 13, 14},
                {12},
                {12, 2},
                {17, 16},
                {15, 17},
                {15, 16}
        };

        HashMap<Integer, HashSet<Integer>> friends = new HashMap<>();
        for (int i = 0; i < paths.length; i++) {
            friends.put(i, new HashSet<>());
            for (int j = 0; j < paths[i].length; j++) {
                friends.get(i).add(paths[i][j]);
            }
        }

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        while (true) {
            String command = reader.readLine();

            if (command.equals("q")) {
                break;
            } else if (command.equals("i")) {
                int x = Integer.parseInt(reader.readLine()) - 1;
                int y = Integer.parseInt(reader.readLine()) - 1;
                add_friend(x, y, friends);
            } else if (command.equals("d")) {
                int x = Integer.parseInt(reader.readLine()) - 1;
                int y = Integer.parseInt(reader.readLine()) - 1;
                remove_friend(x, y, friends);
            } else if (command.equals("n")) {
                int x = Integer.parseInt(reader.readLine()) - 1;
                System.out.println(count_friend(x, friends));
            } else if (command.equals("f")) {
                int x = Integer.parseInt(reader.readLine()) - 1;
                System.out.println(f_of_f(x, friends));
            } else if (command.equals("s")) {
                int x = Integer.parseInt(reader.readLine()) - 1;
                int y = Integer.parseInt(reader.readLine()) - 1;
                int result = d_of_s(x, y, friends);

                if (result != -1) {
                    System.out.println(result);
                } else {
                    System.out.println("Not connected");
                }
            }
        }
    }
}
