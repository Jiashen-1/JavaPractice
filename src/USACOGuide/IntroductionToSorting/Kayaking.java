package USACOGuide.IntroductionToSorting;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.StringTokenizer;

public class Kayaking {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        ArrayList<Integer> weight = new ArrayList<>();
        int n = Integer.parseInt(reader.readLine());
        StringTokenizer token = new StringTokenizer(reader.readLine());
        for (int i = 0; i < n * 2; i++) {
            weight.add(Integer.parseInt(token.nextToken()));
        }

        weight.sort(Comparator.naturalOrder());
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < n * 2 - 1; i++) {
            for (int j = i + 1; j < n * 2; j++) {
                //System.out.println("----------");
                int sum = 0;
                int remove1 = weight.get(i);
                int remove2 = weight.get(j);

                weight.remove(i);
                weight.remove(j - 1);

                for (int k = 0; k < weight.size(); k+= 2) {
                    int first = weight.get(k);
                    int second = weight.get(k + 1);
                    int diff = Math.abs(second-first);
                    sum += diff;
                    //System.out.println(diff);
                }
                //System.out.println(sum);

                weight.add(i, remove1);
                weight.add(j, remove2);

                min = Math.min(sum, min);
            }
        }

        System.out.println(min);
    }
}