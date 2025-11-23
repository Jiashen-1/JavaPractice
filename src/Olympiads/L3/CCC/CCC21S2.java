package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class CCC21S2 {
    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    
    public static void main(String[] args) throws Exception{
        int m = read();
        int n = read();
        int k = read();
        
        int[] rows = new int[m];
        int[] columns = new int[n];

        for (int i = 0; i < k; i++) {
            StringTokenizer next = new StringTokenizer(reader.readLine());
            String t = next.nextToken();
            int v = p(next.nextToken());

            if (t.equals("C")) {
                columns[v - 1]++;
            } else {
                rows[v - 1]++;
            }
        }

        int count = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int amount = (rows[i] + columns[j]) % 2;
                if (amount == 1) count++;
            }
        }

        System.out.println(count);
    }

    static int read() throws Exception{
        return Integer.parseInt(reader.readLine());
    }
    static int p(String t) {
        return Integer.parseInt(t);
    }
}
