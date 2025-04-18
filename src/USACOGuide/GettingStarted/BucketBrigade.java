package USACOGuide.GettingStarted;

import java.util.*;
import java.io.*;

public class BucketBrigade {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("buckets.in"));
        int[] barn = {0,0};
        int[] rock = {0,0};
        int[] lake = {0,0};

        for(int i = 0; i < 10; i++) {
            String data = reader.readLine();

            int b = data.indexOf("B");
            int r = data.indexOf("R");
            int l = data.indexOf("L");

            if (b != -1) {
                barn = new int[]{b, i};
            }
            if (r != -1) {
                rock = new int[]{r, i};
            }
            if (l != -1) {
                lake = new int[]{l, i};
            }
        }
        reader.close();
        PrintWriter wr = new PrintWriter("buckets.out");

        int[] bounds = {lake[0]-barn[0], lake[1]-barn[1]};
        int count = Math.abs(bounds[0]) + Math.abs(bounds[1]) - 1;
        if (lake[0] == barn[0] && rock[0] == lake[0]) {
            int min = Math.min(lake[1], barn[1]);
            int max = Math.max(lake[1], barn[1]);

            if (rock[1] >= min && rock[1] <= max) {
                count += 2;
            }
        }
        if (lake[1] == barn[1] && rock[1] == lake[1]) {
            int min = Math.min(lake[0], barn[0]);
            int max = Math.max(lake[0], barn[0]);

            if (rock[0] >= min && rock[0] <= max) {
                count += 2;
            }
        }
        System.out.println(count);
        wr.println(count);
        wr.close();
    }
}
