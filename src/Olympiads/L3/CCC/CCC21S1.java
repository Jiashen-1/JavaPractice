package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class CCC21S1 {
    static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    public static void main(String[] args) throws Exception{
        int n = r();
        StringTokenizer leftRight = new StringTokenizer(reader.readLine());
        StringTokenizer width = new StringTokenizer(reader.readLine());
        double sum = 0;
        int left = p(leftRight.nextToken());

        for (int i = 0; i < n; i++) {
            int right = p(leftRight.nextToken());
            int w = p(width.nextToken());

            sum += (Math.min(left, right)) * w + ((double) (w * (Math.max(left, right) - Math.min(left, right))) / 2);
            left = right;
        }

        System.out.println(sum);
    }

    static int r() throws Exception{
        return Integer.parseInt(reader.readLine());
    }
    static int p(String t) {
        return Integer.parseInt(t);
    }
}
