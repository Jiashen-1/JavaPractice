package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class CCC26J4 {
    public static void main(String[] args) throws Exception {
        HashSet<Pair> h = new HashSet<>();

        HashMap<Character, Pair> directions = new HashMap<>();
        directions.put('N', new Pair(0, -1));
        directions.put('E', new Pair(1, 0));
        directions.put('S', new Pair(0, 1));
        directions.put('W', new Pair(-1, 0));

        int M = Integer.parseInt(reader.readLine());
        int currPosX = 0;
        int currPosY = 0;
        h.add(new Pair(0, 0));
        int count = 0;
        for (int i = 0; i < M; i++) {
            String data = reader.readLine();
            char dir = data.charAt(0);
            int changeX = directions.get(dir).a();
            int changeY = directions.get(dir).b();

            int amount = Integer.parseInt(data.substring(1));
            for (int j = 0; j < amount; j++) {
                currPosX += changeX;
                currPosY += changeY;
                Pair p = new Pair(currPosX, currPosY);
                if (h.contains(p)) count++;
                h.add(p);
            }
        }

        System.out.println(count);
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
    static int p() throws Exception { return Integer.parseInt(reader.readLine()); }
}