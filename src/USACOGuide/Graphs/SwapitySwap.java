package USACOGuide.Graphs;

import java.io.*;
import java.util.*;

public class SwapitySwap {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("swap.in"));
        PrintWriter writer = new PrintWriter("swap.out");

        int cycleCount = 0;

        StringTokenizer st = new StringTokenizer(reader.readLine());
        int K = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        StringTokenizer st1 = new StringTokenizer(reader.readLine());
        StringTokenizer st2 = new StringTokenizer(reader.readLine());
        int A1 = Integer.parseInt(st1.nextToken());
        int A2 = Integer.parseInt(st1.nextToken());
        int B1 = Integer.parseInt(st2.nextToken());
        int B2 = Integer.parseInt(st2.nextToken());

        int[] data = new int[K];
        for (int i = 1; i <= K; i++) { data[i - 1] = i; }

        boolean done = M == 0;

        while (!done) {
            //System.out.println("-------------");
            int[] a = data.clone();
            int a1 = A2 - 1;
            for (int i = A1 - 1; i <= A2 - 1; i++) {
                data[i] = a[a1];
                a1--;
            }
            //System.out.println(Arrays.toString(data));
            int[] b = data.clone();
            int b1 = B2 - 1;
            for (int i = B1 - 1; i <= B2 - 1; i++) {
                data[i] = b[b1];
                b1--;
            }

            cycleCount++;

            //check if sorted

            done = true;
            for (int i = 1; i < data.length; i++) {
                if (data[i] < data[i - 1]) {
                    done = false;
                    break;
                }
            }
        }

        //System.out.println(cycleCount);
        int left = M % cycleCount;

        for (int wa = 0; wa < left; wa++) {
            int[] a = data.clone();
            int a1 = A2 - 1;
            for (int i = A1 - 1; i <= A2 - 1; i++) {
                data[i] = a[a1];
                a1--;
            }
            int[] b = data.clone();
            int b1 = B2 - 1;
            for (int i = B1 - 1; i <= B2 - 1; i++) {
                data[i] = b[b1];
                b1--;
            }
        }

        for (int i: data){
            System.out.println(i);
            writer.println(i);
        }

        writer.close();
    }
}