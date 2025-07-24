package USACOGuide.RectangleGeometry;

import java.io.*;
import java.util.*;

public class BlockedBillboard {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("billboard.in"));
        PrintWriter writer = new PrintWriter("billboard.out");
        StringTokenizer st = new StringTokenizer(reader.readLine());
        int[] b1a = {Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken())};
        int[] b1b = {Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken())};
        st = new StringTokenizer(reader.readLine());
        int[] b2a = {Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken())};
        int[] b2b = {Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken())};
        st = new StringTokenizer(reader.readLine());
        int[] b3a = {Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken())};
        int[] b3b = {Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken())};
        reader.close();

        int bill1Total = (b1b[0] - b1a[0]) * (b1b[1] - b1a[1]);
        int bill2Total = (b2b[0] - b2a[0]) * (b2b[1] - b2a[1]);

        int total = bill1Total + bill2Total;

        for (double x = b3a[0] + 0.5; x <= b3b[0] - 0.5; x++) {
            for (double y = b3a[1] + 0.5; y <= b3b[1] - 0.5; y++) {
                //bill 1
                if ((x > b1a[0] && x < b1b[0]) && (y > b1a[1] && y < b1b[1])) {
                    total--;
                }
                //bill 2
                if ((x > b2a[0] && x < b2b[0]) && (y > b2a[1] && y < b2b[1])) {
                    total--;
                }
            }
        }

        writer.println(total);
        writer.close();
    }
}