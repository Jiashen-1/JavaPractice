package Olympiads.L3.CCC;


import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class CCC02S4 {
    public static void main(String[] args) throws Exception {
        int M = Integer.parseInt(reader.readLine());
        int N = Integer.parseInt(reader.readLine());
        int[] group = new int[N + 1];
        String[] names = new String[N + 1];
        int[] shortest = new int[N + 1];
        int[] people = new int[N + 1];

        for (int i = 0; i < N; i++) {
            String name = reader.readLine();
            int l = Integer.parseInt(reader.readLine());
            people[i] = l;
            names[i] = name;
        }

        shortest[N - 1] = people[N - 1];
        for (int i = N - 2; i >= 0; i--) {
            shortest[i] = shortest[i + 1] + people[i];
        }

        for (int i = 0; i < N; i++) {
            group[i] = i + 1;
        }

        for (int i = N - 2; i >= 0; i--) {
            int largest = -1;
            for (int j = i; j < Math.min(i + M, N); j++) {
                largest = Math.max(largest, people[j]);
                if (largest + shortest[j + 1] < shortest[i]) {
                    shortest[i] = largest + shortest[j + 1];
                    group[i] = j + 1;
                }
            }
        }

        System.out.println("Total Time: " + shortest[0]);
        int c = 0;
        while (c != N) {
            int nextGroup = group[c];
            for (int i = c; i < nextGroup; i++) {
                System.out.print(names[i]);
                System.out.print(" ");
            }
            System.out.println();
            c = nextGroup;
        }
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
    static int p() throws Exception { return Integer.parseInt(reader.readLine()); }
}