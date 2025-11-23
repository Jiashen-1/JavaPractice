package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class MockCCC18J3 {
    public static void main(String[] args) throws Exception{
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer t = new StringTokenizer(reader.readLine());

        double k = Integer.parseInt(t.nextToken());
        double p = Integer.parseInt(t.nextToken());
        double x = Integer.parseInt(t.nextToken());
        double min = Double.MAX_VALUE;
        double m = 1;

        while (m*x + k*p/m < min) {
            min = m*x + k*p/m;
            m++;
        }

        System.out.printf("%.3f", min);
        System.out.print("\n");
    }
}
