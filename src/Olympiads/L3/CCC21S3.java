package Olympiads.L3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class CCC21S3 {
    public static void main(String[] args) throws Exception{
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(reader.readLine());

        int minx = 1000000000;
        int maxx = 0;
        int[][] pwd = new int[N][3];

        for (int i = 0; i < N; i++) {
            StringTokenizer t = new StringTokenizer(reader.readLine());
            int p = Integer.parseInt(t.nextToken());
            int w = Integer.parseInt(t.nextToken());
            int d = Integer.parseInt(t.nextToken());
            pwd[i][0] = p;
            pwd[i][1] = w;
            pwd[i][2] = d;
            minx = Math.min(p, minx);
            maxx = Math.min(p, maxx);
        }

        
    }
}
