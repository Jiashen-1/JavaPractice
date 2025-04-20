package USACOGuide.Bronze.Simulation;

import java.util.*;
import java.io.*;

public class TheCowSignal {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("cowsignal.in"));
        StringTokenizer first = new StringTokenizer(reader.readLine());
        int m = Integer.parseInt(first.nextToken());
        int n = Integer.parseInt(first.nextToken());
        int k = Integer.parseInt(first.nextToken());
        PrintWriter asd = new PrintWriter("cowsignal.out");

        StringBuilder a = new StringBuilder();

        for (int i = 0; i < m; i++) {
            StringBuilder finalised = new StringBuilder();
            String nextOne = reader.readLine();

            for (int j = 0; j < nextOne.length(); j++) {
                String amongUs = String.valueOf(nextOne.charAt(j)).repeat(k);
                finalised.append(amongUs);
            }
            a.append((finalised.toString() + "\n").repeat(k));
        }
        System.out.println(a.toString().strip());
        asd.println(a.toString().strip());
        asd.close();
    }
}

