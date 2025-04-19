package USACOGuide.Bronze.Simulation;

import java.util.*;
import java.io.*;

public class ShellGame {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("shell.in"));//new InputStreamReader(System.in));
        PrintWriter wr = new PrintWriter("shell.out");
        ArrayList<int[]> games = new ArrayList<>();

        int gameNum = Integer.parseInt(reader.readLine());

        for(int i = 0; i < gameNum; i ++) {
            games.add(Arrays.stream(reader.readLine().split(" ")).mapToInt(Integer::parseInt).toArray());
        }

        int first = simulate(new boolean[]{false, false, true}, games);
        int second = simulate(new boolean[]{false, true, false}, games);
        int third = simulate(new boolean[]{true, false, false}, games);
        int biggest = Math.max(first, Math.max(second, third));

        System.out.println(biggest);
        wr.println(biggest);
        wr.close();
    }

    private static int simulate(boolean[] start, ArrayList<int[]> games) {
        int points = 0;
        for (int[] game : games) {
            boolean val1 = start[game[0] - 1];
            boolean val2 = start[game[1] - 1];

            start[game[0] - 1] = val2;
            start[game[1] - 1] = val1;

            if (start[game[2] - 1]) {
                points++;
            }
        }
        return points;
    }
}
