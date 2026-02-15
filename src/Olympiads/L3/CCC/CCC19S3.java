package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

public class CCC19S3 {
    static int min = -1000000001;
    static int[][] grid = new int[3][3];

    static int c(int[][] grid) {
        int a = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (grid[j][i] != min) a++;
            }
        }
        return a;
    }
    static void run(int[][] grid) {
        for (int l = 0; l < 100; l++) {
            for (int i = 0; i < 3; i++) {
                if (grid[i][1] != min && grid[i][2] != min) grid[i][0] = 2 * grid[i][1] - grid[i][2];
                if (grid[i][0] != min && grid[i][2] != min) {
                    if ((grid[i][0] + grid[i][2]) % 2 == 0) {
                        grid[i][1] = (grid[i][0] + grid[i][2]) / 2;
                    }
                }
                if (grid[i][0] != min && grid[i][1] != min) grid[i][2] = grid[i][0] + (grid[i][1] - grid[i][0]) * 2;

                if (grid[1][i] != min && grid[2][i] != min) grid[0][i] = 2 * grid[1][i] - grid[2][i];
                if (grid[0][i] != min && grid[2][i] != min) {
                    if ((grid[0][i] + grid[2][i]) % 2 == 0) {
                        grid[1][i] = (grid[0][i] + grid[2][i]) / 2;
                    }
                }
                if (grid[0][i] != min && grid[1][i] != min) grid[2][i] = grid[0][i] + (grid[1][i] - grid[0][i]) * 2;
            }
        }
    }

    static boolean isFullRow(int row) {
        for (int i = 0; i < 2; i++) {
            if (grid[row][i] == min) return false;
        }
        return true;
    }

    static boolean isFullCol(int col) {
        for (int i = 0; i < 2; i++) {
            if (grid[i][col] == min) return false;
        }
        return true;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        for (int i = 0; i < 3; i++) {
            grid[i] = Arrays.stream(reader.readLine().split((" "))).map(a -> {
                return a.equals("X") ? min : Integer.parseInt(a);
            }).mapToInt(Integer::intValue).toArray();
        }
        int[][] middles = {
                {0, 1},
                {1, 0},
                {1, 2},
                {2, 1}
        };

        run(grid);
        int filled = c(grid);

        if (filled != 9) {
            if (grid[1][1] == min) {
                grid[1][1] = 1;
                run(grid);
            }
            for(int[] i : middles) {
                if (grid[i[0]][i[1]] == min) {
                    grid[i[0]][i[1]] = 1;
                    run(grid);
                }
            }

            for (int i = 0; i < 2; i++) {
                if (!isFullRow(i)) {
                    grid[i][0] = (grid[i][1] + 1) % 2;
                    run(grid);
                }
                if (!isFullCol(i)) {
                    grid[0][i] = (grid[1][i] + 1) % 2;
                    run(grid);
                }
            }

        }

        for (int i = 0; i < 3; i++) {
            StringBuilder b = new StringBuilder();
            for (int j = 0; j < 3; j++) {
                b.append(grid[i][j]).append(" ");
            }
            System.out.println(b.toString().strip());
        }
    }
}
