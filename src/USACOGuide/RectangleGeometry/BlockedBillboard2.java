package USACOGuide.RectangleGeometry;

import java.io.*;
import java.util.*;

public class BlockedBillboard2 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("billboard.in"));
        PrintWriter writer = new PrintWriter("billboard.out");

        StringTokenizer st = new StringTokenizer(reader.readLine());
        int bl_x2 = Integer.parseInt(st.nextToken());
        int bl_y2 = Integer.parseInt(st.nextToken());
        int tr_x2 = Integer.parseInt(st.nextToken());
        int tr_y2 = Integer.parseInt(st.nextToken());
        StringTokenizer st1 = new StringTokenizer(reader.readLine());
        int bl_x1 = Integer.parseInt(st1.nextToken());
        int bl_y1 = Integer.parseInt(st1.nextToken());
        int tr_x1 = Integer.parseInt(st1.nextToken());
        int tr_y1 = Integer.parseInt(st1.nextToken());
        reader.close();

        int[] bl_inter = {Math.max(bl_x1, bl_x2), Math.max(bl_y1, bl_y2)};
        int[] tr_inter = {Math.min(tr_x1, tr_x2), Math.min(tr_y1, tr_y2)};
        int w = tr_inter[0] - bl_inter[0];
        int l = tr_inter[1] - bl_inter[1];

        int lawnMowerLength = tr_y2 - bl_y2;
        int lawnMowerWidth = tr_x2 - bl_x2;

        int area = lawnMowerLength * lawnMowerWidth;

        if (w > 0 && l > 0) {

            if (
                    ((w == lawnMowerWidth)
                            ||
                            (l == lawnMowerLength))
                            &&
                            ((bl_x2 == bl_inter[0] && bl_y2 == bl_inter[1]) || (tr_x2 == tr_inter[0] && tr_y2 == tr_inter[1]))
            ) {
                area -= l * w;
            }
        }

        writer.println(area);
        writer.close();
    }
}