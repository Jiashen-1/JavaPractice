package USACOGuide.Bronze.Simulation;

import java.util.*;
import java.io.*;

public class SpeedingTicket {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("speeding.in"));//new InputStreamReader(System.in));
        StringTokenizer fsdnj = new StringTokenizer(reader.readLine());
        PrintWriter fasd = new PrintWriter("speeding.out");

        int n = Integer.parseInt(fsdnj.nextToken());
        int m = Integer.parseInt(fsdnj.nextToken());

        ArrayList<int[]> data = new ArrayList<>();
        ArrayList<int[]> data2 = new ArrayList<>();

        int prev = 0;
        for (int i = 0; i < n; i++) {
            StringTokenizer asdf = new StringTokenizer(reader.readLine());
            int next = Integer.parseInt(asdf.nextToken());
            data.add(new int[]{prev + 1, prev + next, Integer.parseInt(asdf.nextToken())});
            prev += next;
        }
        prev = 0;
        for (int i = 0; i < m; i++) {
            StringTokenizer asdf = new StringTokenizer(reader.readLine());
            int next = Integer.parseInt(asdf.nextToken());
            data2.add(new int[]{prev + 1, prev + next, Integer.parseInt(asdf.nextToken())});
            prev += next;
        }
        reader.close();

        int max = 0;

        for (int i = 1; i <= 100; i++) {
            int maximum = search(data, i);
            int current = search(data2, i);
            int diff = current - maximum;
            if (current > maximum && diff > max) {
                max = diff;
            }
        }

        System.out.println(max);
        fasd.println(max);
        fasd.close();
    }

    private static int search(ArrayList<int[]> data, int time) {
        for(int[] d : data) {
            if (d[0] <= time && time <= d[1]) return d[2];
        }
        return 0;
    }
}
