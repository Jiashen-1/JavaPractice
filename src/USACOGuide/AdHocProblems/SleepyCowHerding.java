package USACOGuide.AdHocProblems;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.StringTokenizer;

public class SleepyCowHerding {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("herding.in"));
        PrintWriter writer = new PrintWriter("herding.out");
        StringTokenizer bed = new StringTokenizer(reader.readLine());

        ArrayList<Integer> data = new ArrayList<>();
        data.add(Integer.parseInt(bed.nextToken()));
        data.add(Integer.parseInt(bed.nextToken()));
        data.add(Integer.parseInt(bed.nextToken()));
        data.sort(Comparator.naturalOrder());

        int a = data.get(0);
        int b = data.get(1);
        int c = data.get(2);

        if (a + 1 == b && b + 1 == c) {
            writer.println(0);
            writer.println(0);
        } else if (a + 1 == b) {
            int dis = Math.abs(c - b);

            if (dis == 2) {
                writer.println(1);
            } else {
                writer.println(2);
            }

            writer.println(dis - 1);
        } else if (b + 1 == c) {
            int dis = Math.abs(b - a);

            if (dis == 2) {
                writer.println(1);
            } else {
                writer.println(2);
            }

            writer.println(dis - 1);
        } else {
            int minDis = Math.min(Math.abs(c-b), Math.abs(b-a));

            if (minDis == 2) {
                writer.println(1);
            } else {
                writer.println(2);
            }

            int maxDis = Math.max(Math.abs(c-b), Math.abs(b-a));

            writer.println(maxDis - 1);
        }

        writer.close();
    }
}