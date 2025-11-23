package Olympiads.L3.CCC;

import java.io.*;
import java.util.*;

public class CCC13S4 {

    static ArrayList<ArrayList<Integer>> greater = new ArrayList<>();

    static boolean bfs(int a, int b) {
        HashSet<Integer> v = new HashSet<>();
        Queue<Integer> q = new ArrayDeque<>();
        q.add(a);

        while (!q.isEmpty()) {
            int next = q.poll();

            for(int greaters : greater.get(next)) {
                if (greaters == b) {
                    return true;
                }

                if (!v.contains(greaters)) {
                    v.add(greaters);
                    q.add(greaters);
                }
            }
        }
        return false;
    }

    public static void main(String[] args) throws Exception{
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer a = new StringTokenizer(reader.readLine());
        int n = Integer.parseInt(a.nextToken());
        int m = Integer.parseInt(a.nextToken());


        for (int i = 0; i < n; i++) {
            greater.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            StringTokenizer x_y = new StringTokenizer(reader.readLine());
            int x = Integer.parseInt(x_y.nextToken());
            int y = Integer.parseInt(x_y.nextToken());
            greater.get(x - 1).add(y - 1);
        }

        StringTokenizer a_to_b = new StringTokenizer(reader.readLine());
        int[] ppl = {Integer.parseInt(a_to_b.nextToken()), Integer.parseInt(a_to_b.nextToken())};

        if (bfs(ppl[0] - 1, ppl[1] - 1)) {
            System.out.println("yes");
        } else if (bfs(ppl[1] - 1, ppl[0] - 1)) {
            System.out.println("no");
        } else System.out.println("unknown");
    }
}
