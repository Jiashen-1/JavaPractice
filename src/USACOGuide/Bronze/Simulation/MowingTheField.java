package USACOGuide.Bronze.Simulation;

import java.util.*;
import java.io.*;

public class MowingTheField {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("mowing.in"));//new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine());
        HashMap<String, Integer> exploreData = new HashMap<>();
        int time = 0;
        int[] pos = {0,0};
        int min = 1000000000;
        exploreData.put("0,0", 0);
        for (int i = 0; i < n; i++) {
            StringTokenizer d = new StringTokenizer(reader.readLine());
            String direction = d.nextToken();
            int amount = Integer.parseInt(d.nextToken());

            for (int j = 0; j < amount; j++) {
                time++;

                if (direction.equals("N")) {
                    pos[1]++;
                } else if (direction.equals("S")) {
                    pos[1]--;
                } else if (direction.equals("E")) {
                    pos[0]++;
                } else {
                    pos[0]--;
                }

                if (exploreData.containsKey(pos[0] + "," + pos[1])) {
                    int posTime = exploreData.get(pos[0] + "," + pos[1]);
                    int t = time - posTime;
                    if (t < min) {
                        min = t;
                    }

                    exploreData.replace(pos[0] + "," + pos[1], time);
                } else {
                    exploreData.put(pos[0] + "," + pos[1], time);
                }
            }
        }

        PrintWriter writer = new PrintWriter("mowing.out");

        if (min == 1000000000) {
            writer.println(-1);
        } else writer.println(min);

        writer.close();
    }
}