package USACOGuide.Bronze.Simulation;

import java.util.*;
import java.io.*;

public class CircularBarn {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("barn.in"));//new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine());
        int[] amounts = new int[n];

        for(int i = 0; i < n; i++) {
            int r = Integer.parseInt(reader.readLine());
            amounts[i] = r;
        }

        int min = -1;

        //remember when indexing to sub 1

        for (int i = 1; i <= n; i++) {
            int total = 0;
            for(int j = 1; j <= n; j++) {
                int distance = j - i;

                if (j < i) {
                    distance = n - i + j;
                }
                total += amounts[j - 1] * distance;
            }

            if (min == -1 || total < min) {
                min = total;
            }
        }

        PrintWriter writer = new PrintWriter("cbarn.out");
        writer.println(min);
        writer.close();
    }
}