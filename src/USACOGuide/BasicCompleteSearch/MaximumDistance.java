package USACOGuide.BasicCompleteSearch;

import java.io.*;
import java.lang.*;
import java.util.*;

public class MaximumDistance {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine());
        StringTokenizer Xpos = new StringTokenizer(reader.readLine());
        StringTokenizer Ypos = new StringTokenizer(reader.readLine());

        ArrayList<coord> coords = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int x = Integer.parseInt(Xpos.nextToken());
            int y = Integer.parseInt(Ypos.nextToken());
            coords.add(new coord(x,y));
        }

        int maximum = 0;

        for (int i = 0; i < coords.size() - 1; i++) {
            coord one = coords.get(i);
            for (int j = i + 1; j < coords.size(); j++) {
                coord two = coords.get(j);
                int distance = (int) (Math.pow((two.y-one.y), 2) + Math.pow((two.x-one.x), 2));
                if (maximum < distance) {
                    maximum = distance;
                }
            }
        }

        System.out.println(maximum);
    }
}

class coord {
    public int x;
    public int y;

    public coord(int x1, int y1) {
        x = x1;
        y = y1;
    }
}