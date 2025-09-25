package Olympiads.L3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.Buffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.StringTokenizer;

public class CCC09S3 {
    static void add_friend(int a, int b, ArrayList<HashSet<Integer>> d) {
        d.get(a).add(b);
        d.get(b).add(a);
    }

    static void remove_friend(int a, int b, ArrayList<HashSet<Integer>> d) {
        d.get(a).remove(b);
        d.get(b).remove(a);
    }

    static int count_friend(int a, ArrayList<HashSet<Integer>> d) {
        return d.get(a).size();
    }

    static int[] get_pair(BufferedReader reader) throws Exception {
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int a = Integer.parseInt(t.nextToken());
        int b = Integer.parseInt(t.nextToken());
        return new int[]{a, b};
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

        ArrayList<HashSet<Integer>> friends = new ArrayList<>();
        for (int i = 0; i < paths.length; i++) {
            friends.add(new HashSet<>());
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

            }
        }
    }
}
