package USACOGuide.BasicCompleteSearch;

import java.io.*;
import java.lang.*;
import java.util.*;

public class BovineGenomics{
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("cownomics.in"));
        String[] datas = reader.readLine().split(" ");
        int n = Integer.parseInt(datas[0]);
        int m = Integer.parseInt(datas[1]);

        String[] genomesPlain = new String[n];
        String[] genomesSpotted = new String[n];

        for (int i = 0; i < n; i++) {
            genomesSpotted[i] = reader.readLine();
        }
        for (int i = 0; i < n; i++) {
            genomesPlain[i] = reader.readLine();
        }
        reader.close();

        int count = 0;

        for (int i = 0; i < m; i++) {
            Set<String> Plain = new HashSet<>();
            Set<String> Spotted = new HashSet<>();

            for (int j = 0; j < n; j++) {
                Spotted.add(String.valueOf(genomesSpotted[j].charAt(i)));
            }
            for (int j = 0; j < n; j++) {
                Plain.add(String.valueOf(genomesPlain[j].charAt(i)));
            }

            Plain.retainAll(Spotted);
            if (Plain.isEmpty()) {
                count++;
            }
        }

        PrintWriter writer = new PrintWriter("cownomics.out");
        writer.println(count);
        System.out.println(count);
        writer.close();
    }
}