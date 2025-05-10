package USACOGuide.BasicCompleteSearch;

import java.io.*;
import java.lang.*;
import java.util.*;

public class DaisyChains {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine());
        ArrayList<Double> flowers = new ArrayList<>();
        StringTokenizer fsdg = new StringTokenizer(reader.readLine());

        for (int i = 0; i < n; i++) {
            flowers.add(Double.parseDouble(fsdg.nextToken()));
        }

        int am = 0;

        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                List<Double> s = flowers.subList(i, j + 1);
                double sum = 0;

                for(double a : s) {
                    sum += a;
                }

                double av = sum / s.size();

                //System.out.println(s + ":" + sum + ":" + av);
                am += s.contains(av) ? 1 : 0;
            }
        }

        System.out.println(am + flowers.size());
    }
}