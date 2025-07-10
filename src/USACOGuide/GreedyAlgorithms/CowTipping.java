package USACOGuide.GreedyAlgorithms;

import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;

public class CowTipping {
    static int[][] grid;
    static int n;

    private static boolean complete() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    return false;
                }
            }
        }

        return true;
    }

    private static void flip(int x, int y) {
        for (int i = 0; i <= y; i++) {
            for (int j = 0; j <= x; j++) {
                if (grid[i][j] == 1) {
                    grid[i][j] = 0;
                } else {
                    grid[i][j] = 1;
                }
            }
        }
    }

    public static void main(String[] args) throws IOException {
        PrintWriter writer = new PrintWriter("cowtip.out");
        n = p(r());
        grid = new int[n][n];

        for (int i = 0; i < n; i++) {
            String data = r();
            for (int j = 0; j < n; j++) {
                grid[i][j] = p(String.valueOf(data.charAt(j)));
            }
        }

        //start from bottom right, moving left then up and flipping until done
        int count = 0;

        if (!complete()) {
            System.out.println("incomplete");

            for (int i = n - 1; i >= 0; i--) {
                for (int j = n - 1; j >= 0; j--) {
                    if (grid[i][j] == 1){
                        flip(j, i);
                        count++;

                        for (int k = 0; k < n; k++) {
                            System.out.println(Arrays.toString(grid[k]));
                        }
                        System.out.println();
                    }
                }
            }
        }

        writer.println(count);
        writer.close();
    }

    static BufferedReader reader;

    static {
        try {
            reader = new BufferedReader(new FileReader("cowtip.in"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public CowTipping() throws Exception {}

    public static String r() throws IOException { // quick read
        return reader.readLine();
    }

    public static int p(String n) { // quick parse
        return Integer.parseInt(n);
    }

    public static StringTokenizer s(String a) { // quick tokenize
        return new StringTokenizer(a);
    }
}