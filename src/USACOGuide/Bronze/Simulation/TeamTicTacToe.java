package USACOGuide.Bronze.Simulation;

import java.util.*;
import java.io.*;

public class TeamTicTacToe {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("tttt.in"));//new InputStreamReader(System.in));
        int[][][] matrix = {
                //Horizontal
                {{0,0},{1,0},{2,0}},
                {{0,1},{1,1},{2,1}},
                {{0,2},{1,2},{2,2}},
                //Vertical
                {{0,0},{0,1},{0,2}},
                {{1,0},{1,1},{1,2}},
                {{2,0},{2,1},{2,2}},
                //Diagonal
                {{0,0},{1,1},{2,2}},
                {{0,2},{1,1},{2,0}}
        };

        char[][] grid = {
                new char[3],
                new char[3],
                new char[3]
        };

        for (int i = 0; i < 3; i++) {
            String data = reader.readLine();

            for (int j = 0; j < 3; j++) {
                char a = data.charAt(j);
                grid[i][j] = a;
            }
        }

        Arrays.stream(grid).forEach(n -> {
            System.out.println(n[0] + " _ " + n[1] + " _ " + n[2]);
        });

        reader.close();

        int fir = first(grid);
        int sec = second(grid);

        PrintWriter writer = new PrintWriter("tttt.out");
        writer.println(fir);
        writer.println(sec);
        System.out.println(fir);
        System.out.println(sec);
        writer.close();
    }

    private static int first(char[][] grid) {
        Set<Character> wins = new HashSet<>();
        int count = 0;

        for (int i = 0; i < 3; i++) {
            char init = grid[i][0];
            if (init == grid[i][1] && init == grid[i][2]) {
                if (!wins.contains(init)) {
                    count++;
                    wins.add(init);
                }

            }
        }

        for (int i = 0; i < 3; i++) {
            char init = grid[0][i];
            if (init == grid[1][i] && init == grid[2][i]) {
                if (!wins.contains(init)) {
                    count++;
                    wins.add(init);
                }
            }
        }

        char init = grid[0][0];

        if (init == grid[1][1] && init == grid[2][2]) {
            if (!wins.contains(init)) {
                count++;
                wins.add(init);
            }
        }

        char init2 = grid[2][0];

        if (init2 == grid[1][1] && init2 == grid[0][2]) {
            if (!wins.contains(init2)) {
                count++;
                wins.add(init2);
            }
        }

        return count;
    }

    private static int second(char[][] grid) {
        int count = 0;

        for (char i = 'A'; i <= 'Z'; i++) {
            for (char j = (char)((int) i + 1); j <= 'Z'; j++) {
                boolean win = false;

                ArrayList<Character> init = new ArrayList<>();
                init.add(i);
                init.add(j);
                for (int c = 0; c < 3; c++) {
                    char a = grid[c][0];
                    char b = grid[c][1];
                    char bc = grid[c][2];

                    if (init.contains(a) && init.contains(b) && init.contains(bc) && !(a == b && bc == b)) {
                        win = true;
                        break;
                    }
                }

                for (int c = 0; c < 3; c++) {
                    char a = grid[0][c];
                    char b = grid[1][c];
                    char bc = grid[2][c];

                    if (init.contains(a) && init.contains(b) && init.contains(bc) && !(a == b && bc == b)) {
                        win = true;
                        break;
                    }
                }

                char a = grid[0][0];
                char b = grid[1][1];
                char bc = grid[2][2];

                if (init.contains(a) && init.contains(b) && init.contains(bc) && !(a == b && bc == b)) {
                    win = true;
                }

                a = grid[1][1];
                b = grid[0][2];
                bc = grid[2][0];

                if (init.contains(a) && init.contains(b) && init.contains(bc) && !(a == b && bc == b)) {
                    win = true;
                }

                if (win) {
                    count++;
                }
            }
        }

        return count;
    }
}