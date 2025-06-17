package USACOGuide.AdHocProblems;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.Inet4Address;
import java.util.Arrays;
import java.util.StringTokenizer;

public class TamingTheHerd {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("taming.in"));
        int n = Integer.parseInt(reader.readLine());
        StringTokenizer data = new StringTokenizer(reader.readLine());
        PrintWriter writer = new PrintWriter("taming.out");

        int[] current = new int[n];

        for (int i = 0; i < n; i++) {
            int val = Integer.parseInt(data.nextToken());

            current[i] = val;

            if (i == 0 && val > 0) {
                writer.println(-1);
                writer.close();
                return;
            }
        }

        current[0] = 0;

        // mapping everything loop
        boolean negativeOne = false;

        for (int i = 0; i < n; i++) {
            //if it has counter

            if (current[i] != -1) {
                int counter = current[i];
                int setTo = counter;
                // start from i - 1

                for (int j = i - 1; j >= i - counter; j--) {
                    //
                    if (j < 0) {
                        negativeOne = true;
                        break;
                    }
                    //

                    int num = current[j];

                    setTo -= 1;

                    // if not compliant (not what it will be set to), it is -1
                    if (num != -1 && setTo != num) {
                        negativeOne = true;
                        break;
                    }
                    //

                    current[j] = setTo;
                    System.out.println(Arrays.toString(current));
                }
            }

            if (negativeOne) {
                break;
            }
        }

        if (negativeOne) {
            System.out.println("n");
            writer.println(-1);
            writer.close();
            return;
        }

        int min = 0;
        int max = 0;

        for(int i : current) {
            if (i == 0) {
                min++;
            } else if (i == -1) {
                max++;
            }
        }

        max += min;

        writer.println(min + " " + max );
        writer.close();
    }
}