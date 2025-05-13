package USACOGuide.BasicCompleteSearch;

import java.io.*;
import java.lang.*;
import java.util.*;

// This is a very bad solution

public class CowGymnastics {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("gymnastics.in"));//new InputStreamReader(System.in));
        String[] broski = reader.readLine().split(" ");
        int k = Integer.parseInt(broski[0]);
        int n = Integer.parseInt(broski[1]);
        int[][] data = new int[k][n];

        for (int i = 0; i < k; i++) {
            StringTokenizer round = new StringTokenizer(reader.readLine());

            for (int j = 0; j < n; j++) {
                int place = Integer.parseInt(round.nextToken());
                data[i][j] = place;
            }
        }
        reader.close();

        int c = 0;

        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                boolean consistent = true;
                String status;

                if (indexOfOf(data[0],i + 1) < indexOfOf(data[0],j + 1)) {
                    status = "G";
                }  else status = "L";

                for (int l = 1; l < k; l++) {
                    if (status.equals("G") && indexOfOf(data[l],i + 1) > indexOfOf(data[l],j + 1)) {
                        consistent = false;
                    } else if (status.equals("L") && indexOfOf(data[l],i + 1) < indexOfOf(data[l],j + 1)) {
                        consistent = false;
                    }
                }

                if (consistent) {
                    c++;
                    System.out.println((i + 1) + " " + (j + 1));
                }
            }
        }

        PrintWriter writer = new PrintWriter("gymnastics.out");
        writer.println(c);
        System.out.println(c);
        writer.close();
    }

    public static int indexOfOf(int[] man, int want) {
        for (int i = 0; i < man.length; i++) {
            if (man[i] == want) {
                return i;
            }
        }
        System.out.println("Erororr!");
        return -1;
    }
}