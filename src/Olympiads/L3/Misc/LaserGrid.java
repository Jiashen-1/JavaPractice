package Olympiads.L3.Misc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
//https://dmoj.ca/problem/wc18c2s1

public class LaserGrid {
    public static void main(String[] args) throws Exception {
        get();
        int X = g(), Y = g();
        get();
        int N = g(), M = g(), C = g();
        int leftVert = -1;
        int rightVert = 1000001;
        int topHor = -1;
        int bottomHor = 1000001;

        for (int i = 0; i < N; i++) {
            int v = Integer.parseInt(reader.readLine());
            if (v >= leftVert && v < X) {
                leftVert = v;
            }
            if (v <= rightVert && v > X) {
                rightVert = v;
            }
        }

        for (int i = 0; i < M; i++) {
            int v = Integer.parseInt(reader.readLine());
            if (v >= topHor && v < Y) {
                topHor = v;
            }
            if (v <= bottomHor && v > Y) {
                bottomHor = v;
            }
        }

        for (int i = 0; i < C; i++) {
            get();
            int x = g(), y = g();
            if (x > leftVert && x < rightVert && y > topHor && y < bottomHor) {
                System.out.println("Y");
            } else System.out.println("N");
        }
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
}
