package USACOGuide.RectangleGeometry;
import java.io.*;
import java.util.*;

public class SquarePasture {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("square.in"));
        PrintWriter writer = new PrintWriter("square.out");

        StringTokenizer patch1 = new StringTokenizer(reader.readLine());
        StringTokenizer patch2 = new StringTokenizer(reader.readLine());

        int x1 = Integer.parseInt(patch1.nextToken());
        int y1 = Integer.parseInt(patch1.nextToken());
        int x2 = Integer.parseInt(patch1.nextToken());
        int y2 = Integer.parseInt(patch1.nextToken());

        int x3 = Integer.parseInt(patch2.nextToken());
        int y3 = Integer.parseInt(patch2.nextToken());
        int x4 = Integer.parseInt(patch2.nextToken());
        int y4 = Integer.parseInt(patch2.nextToken());

        int minX = Math.min(x1, x3);
        int maxX = Math.max(x2, x4);
        int Xrange = maxX - minX;

        int minY = Math.min(y1, y3);
        int maxY = Math.max(y2, y4);
        int Yrange = maxY - minY;

        int sideLength = Math.max(Xrange, Yrange);
        writer.println(sideLength * sideLength);
        writer.close();
        reader.close();
    }
}