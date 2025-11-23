package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class CCC25S1 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int w = Integer.parseInt(t.nextToken());
        int x = Integer.parseInt(t.nextToken());
        int y = Integer.parseInt(t.nextToken());
        int z = Integer.parseInt(t.nextToken());

        int a = 2*Math.max(w,y) +2*(x+z);
        int c = 2*Math.max(x,z) +2*(w+y);

        System.out.println(Math.min(a,c));
    }
}
