package USACOGuide.BasicCompleteSearch;

import java.io.*;
import java.lang.*;
import java.util.*;

public class MilkPails {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("pails.in"));//new InputStreamReader(System.in));
        StringTokenizer a = new StringTokenizer(reader.readLine());
        int x = Integer.parseInt(a.nextToken());
        int y = Integer.parseInt(a.nextToken());
        int z = Integer.parseInt(a.nextToken());

        int max = 0;

        int maxx = Math.floorDiv(z, x);

        for (int i = 0; i <= maxx; i++) {
            int amount = i * x;
            int amounty = Math.floorDiv((z - amount), y);
            amount += amounty*y;

            if(amount > max) {
                max = amount;
            }
        }

        PrintWriter b = new PrintWriter("pails.out");
        b.println(max);
        System.out.println(max);
        b.close();
    }
}