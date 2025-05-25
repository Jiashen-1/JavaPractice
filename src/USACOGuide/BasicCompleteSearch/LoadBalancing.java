package USACOGuide.BasicCompleteSearch;

import java.io.*;
import java.lang.*;
import java.util.*;

class Cowy {
    public int x;
    public int y;

    public Cowy(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

public class LoadBalancing{
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("balancing.in"));//new InputStreamReader(System.in));
        StringTokenizer n_b = new StringTokenizer(reader.readLine());
        int n = Integer.parseInt(n_b.nextToken());
        int b = Integer.parseInt(n_b.nextToken());

        int maximum = n;

        ArrayList<Cowy> cows = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            StringTokenizer a = new StringTokenizer(reader.readLine());
            int x = Integer.parseInt(a.nextToken());
            int y = Integer.parseInt(a.nextToken());

            cows.add(new Cowy(x, y));
        }

        reader.close();

        for (Cowy cow: cows) {
            for (Cowy cowerer: cows) {
                int q1 = 0;
                int q2 = 0;
                int q3 = 0;
                int q4 = 0;

                int xAxis = cow.x + 1;
                int yAxis = cowerer.y + 1;

                if (xAxis < 0 || yAxis < 0) continue;

                for (Cowy cower: cows) {
                    if (cower.x > xAxis && cower.y > yAxis) q1++;
                    else if (cower.x < xAxis && cower.y > yAxis) q2++;
                    else if (cower.x < xAxis && cower.y < yAxis) q3++;
                    else if (cower.x > xAxis && cower.y < yAxis) q4++;
                }

                int m = Math.max(q1, Math.max(q2, Math.max(q3, q4)));

                maximum = Math.min(m, maximum);
            }

        }

        PrintWriter writer = new PrintWriter("balancing.out");
        writer.println(maximum);
        writer.close();
    }
}

