package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class CCC20S4 {
    public static void main(String[] args) throws Exception{
        String n = reader.readLine();
        int size = n.length();
        int[] counts = new int[3];
        for (int i = 0; i < size; i++) counts[n.charAt(i) - 'A']++;
        int max = Integer.MAX_VALUE;

        {
            //abc
            int[] inA = new int[3], inB = new int[3], inC = new int[3];
            for (int i = 0; i < size; i++) {
                int idx = n.charAt(i) - 'A';
                if (i < counts[0]) inA[idx]++;
                else if (i < counts[0] + counts[1]) inB[idx]++;
                else inC[idx]++;
            }

            for (int i = 0; i <= size; i++) {
                int total = getTotal(inA, inB, inC);
                max = Math.min(total, max);
                int rightA_leftB = (counts[0] + i) % size;
                int rightB_leftC = (counts[0] + counts[1] + i) % size;
                int rightC_leftA = (counts[0] + counts[1] + counts[2] + i) % size;
                inA[n.charAt(rightA_leftB) - 'A']++;
                inA[n.charAt(rightC_leftA) - 'A']--;
                inB[n.charAt(rightB_leftC) - 'A']++;
                inB[n.charAt(rightA_leftB) - 'A']--;
                inC[n.charAt(rightC_leftA) - 'A']++;
                inC[n.charAt(rightB_leftC) - 'A']--;
            }
        }

        {
            //acb
            int[] inA = new int[3], inB = new int[3], inC = new int[3];
            for (int i = 0; i < size; i++) {
                int idx = n.charAt(i) - 'A';
                if (i < counts[0]) inA[idx]++;
                else if (i < counts[0] + counts[2]) inC[idx]++;
                else inB[idx]++;
            }

            for (int i = 0; i <= size; i++) {
                int total = getTotal(inA, inB, inC);
                max = Math.min(total, max);
                int rightA_leftC = (counts[0] + i) % size;
                int rightC_leftB = (counts[0] + counts[2] + i) % size;
                int rightB_leftA = (counts[0] + counts[2] + counts[1] + i) % size;
                inA[n.charAt(rightA_leftC) - 'A']++;
                inA[n.charAt(rightB_leftA) - 'A']--;
                inC[n.charAt(rightC_leftB) - 'A']++;
                inC[n.charAt(rightA_leftC) - 'A']--;
                inB[n.charAt(rightB_leftA) - 'A']++;
                inB[n.charAt(rightC_leftB) - 'A']--;
            }
        }

        System.out.println(max);
    }

    private static int getTotal(int[] inA, int[] inB, int[] inC) {
        int bInA = inA[1];
        int cInA = inA[2];
        int aInB = inB[0];
        int bInC = inC[1];
        //total
        return (bInA + cInA) + bInC + Math.max(0, bInA - aInB);
    }

    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer t;

    static void get() throws Exception { t = new StringTokenizer(reader.readLine()); }
    static int g() { return Integer.parseInt(t.nextToken()); }
}
