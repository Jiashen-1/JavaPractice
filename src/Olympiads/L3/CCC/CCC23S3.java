package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class CCC23S3 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());
        int N = Integer.parseInt(t.nextToken());
        int M = Integer.parseInt(t.nextToken());
        int R = Integer.parseInt(t.nextToken());
        int C = Integer.parseInt(t.nextToken());

        char[][] grid = new char[N][M];
        int rowsP = 0;
        int columnsP = 0;

        

        System.out.println(Arrays.deepToString(grid));
    }
}
