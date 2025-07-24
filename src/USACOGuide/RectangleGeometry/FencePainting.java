package USACOGuide.RectangleGeometry;

import java.io.*;
import java.util.*;

public class FencePainting {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("paint.in"));
        PrintWriter writer = new PrintWriter("paint.out");
        StringTokenizer st1 = new StringTokenizer(reader.readLine());
        int a = Integer.parseInt(st1.nextToken());
        int b = Integer.parseInt(st1.nextToken());
        StringTokenizer st2 = new StringTokenizer(reader.readLine());
        int a2 = Integer.parseInt(st2.nextToken());
        int b2 = Integer.parseInt(st2.nextToken());
        reader.close();
        int[] all = {a, b, a2, b2};

        if (a2 <= b && a2 >= a) {
            int max = Math.max(b, b2);

            System.out.println(max - a);
            writer.println(max - a);
        } else if (a <= b2 && a >= a2) {
            int max = Math.max(b, b2);

            System.out.println(max - a2);
            writer.println(max - a2);
        }
        else {
            writer.println(b - a + b2 - a2);
        }

        writer.close();
    }
}