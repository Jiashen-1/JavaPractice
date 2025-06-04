package USACOGuide.IntroductionToSorting;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

public class DistinctNumbers {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        Set<Integer> ints = new HashSet<>();

        int n = Integer.parseInt(reader.readLine());
        StringTokenizer num = new StringTokenizer(reader.readLine());

        for (int i = 0; i < n; i++) {
            ints.add(Integer.parseInt(num.nextToken()));
        }

        System.out.println(ints.size());
    }
}