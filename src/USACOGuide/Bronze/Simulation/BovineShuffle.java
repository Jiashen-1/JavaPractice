package USACOGuide.Bronze.Simulation;

import java.util.*;
import java.io.*;

public class BovineShuffle {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("src/shuffle.in"));
        PrintWriter as = new PrintWriter("src/shuffle.out");
        int cows = Integer.parseInt(reader.readLine());
        int[] one = Arrays.stream(reader.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
        int[] two = Arrays.stream(reader.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();

        for (int i = 0; i < 3; i++) {
            int[] newone = new int[cows];
            for (int j = 0; j < one.length; j++) {
                newone[j] = two[one[j] - 1];
            }
            two = newone;
        }

        for (int i : two) { as.println(i); }

        as.close();
    }
}

