package USACOGuide.Bronze.Simulation;

import java.util.*;
import java.io.*;

public class MixingMilk {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("mixmilk.in"));
        StringTokenizer bA = new StringTokenizer(reader.readLine());
        StringTokenizer bB = new StringTokenizer(reader.readLine());
        StringTokenizer bC = new StringTokenizer(reader.readLine());

        int bucketAs = Integer.parseInt(bA.nextToken());
        int bucketBs = Integer.parseInt(bB.nextToken());
        int bucketCs = Integer.parseInt(bC.nextToken());

        int bucketAm = Integer.parseInt(bA.nextToken());
        int bucketBm = Integer.parseInt(bB.nextToken());
        int bucketCm = Integer.parseInt(bC.nextToken());

        reader.close();

        int control = 0;

        for (int i = 0; i < 100; i++) {
            if (control == 0) {
                int amount = bucketAm;

                if (amount + bucketBm > bucketBs) {
                    amount = bucketBs - bucketBm;
                }
                bucketBm += amount;
                bucketAm -= amount;
                control++;
            } else if (control == 1) {
                int amount = bucketBm;

                if (amount + bucketCm > bucketCs) {
                    amount = bucketCs - bucketCm;
                }
                bucketCm += amount;
                bucketBm -= amount;
                control++;
            } else if (control == 2) {
                int amount = bucketCm;

                if (amount + bucketAm > bucketAs) {
                    amount = bucketAs - bucketAm;
                }
                bucketAm += amount;
                bucketCm -= amount;
                control = 0;
            }
        }

        System.out.println(bucketAm);
        System.out.println(bucketBm);
        System.out.println(bucketCm);
        PrintWriter res = new PrintWriter("mixmilk.out");
        res.println(bucketAm);
        res.println(bucketBm);
        res.println(bucketCm);
        res.close();
    }
}
