package USACOGuide.GettingStarted;
import java.util.*;
import java.io.*;

public class PromotionCounting {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("promote.in"));

        StringTokenizer bronzer = new StringTokenizer(reader.readLine());
        StringTokenizer silverer = new StringTokenizer(reader.readLine());
        StringTokenizer golder = new StringTokenizer(reader.readLine());
        StringTokenizer platter = new StringTokenizer(reader.readLine());

        int bronzeOld = Integer.parseInt(bronzer.nextToken());
        int bronzeNew = Integer.parseInt(bronzer.nextToken());
        int silverOld = Integer.parseInt(silverer.nextToken());
        int silverNew = Integer.parseInt(silverer.nextToken());
        int goldOld = Integer.parseInt(golder.nextToken());
        int goldNew = Integer.parseInt(golder.nextToken());
        int platinumOld = Integer.parseInt(platter.nextToken());
        int platinumNew = Integer.parseInt(platter.nextToken());

        int gp = platinumNew - platinumOld;
        int sg = goldNew - goldOld + gp;
        int bs = silverNew - silverOld + sg;

        PrintWriter s = new PrintWriter("promote.out");
        s.println(bs);
        s.println(sg);
        s.println(gp);
        s.close();
       
        reader.close();
    }
}
