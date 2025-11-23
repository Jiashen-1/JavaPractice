package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class CCC19S1 {
    public static void main(String[] args) throws Exception{
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int hor = 0;
        int ver = 0;

        String d = reader.readLine();

        for (int i = 0; i < d.length(); i++) {
            if (d.charAt(i) == 'H') hor++;
            else ver++;
        }

        hor %= 2;
        ver %= 2;

        int[][] grid = {
                {1,2},
                {3,4}
        };

        if (hor == 1) {
            grid[0] = new int[]{3,4};
            grid[1] = new int[]{1,2};
        }

        if (ver == 1) {
            int temp = grid[0][1];
            grid[0][1] = grid[0][0];
            grid[0][0] = temp;
            temp = grid[1][1];
            grid[1][1] = grid[1][0];
            grid[1][0] = temp;
        }

        for (int i = 0; i < grid.length; i++) {
           StringBuilder a = new StringBuilder();
            for (int j = 0; j < 2; j++) {
                a.append(grid[i][j]).append(" ");
            }
            System.out.println(a.toString().strip());
        }
    }
}
