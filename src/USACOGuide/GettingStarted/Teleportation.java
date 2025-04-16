package USACOGuide.GettingStarted;
import java.io.*;
import java.util.*;

public class Teleportation {
    public static void main(String[] args) throws FileNotFoundException, IOException {
        //
        BufferedReader reader = new BufferedReader(new FileReader("teleport.in"));
        PrintWriter pw = new PrintWriter("teleport.out");
        StringTokenizer a = new StringTokenizer(reader.readLine());

        int start = Integer.parseInt(a.nextToken());
        int end = Integer.parseInt(a.nextToken());
        int tp1 = Integer.parseInt(a.nextToken());
        int tp2 = Integer.parseInt(a.nextToken());

        int normaldis = Math.abs(end - start);

        int enddis = Math.min(Math.abs(end-tp2), Math.abs(end-tp1));
        int startdis = Math.min(Math.abs(start-tp2), Math.abs(start-tp1));

        pw.println(Math.min(normaldis, startdis + enddis));

        pw.close();
    }
}
