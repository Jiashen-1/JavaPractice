package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class MockCCC18J4 {
    public static void main(String[] args) throws Exception {
        Map<Character, Integer> whatisthat = new HashMap<>();
        for (int i = 0; i < 10; i++) {
            whatisthat.put(String.valueOf(i).charAt(0), i);
        }
        char first = 'A';
        for (int i = 10; i <= 35; i++, first++) {
            whatisthat.put(first, i);
        }

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(reader.readLine());
        boolean sorted = true;
        String[] square = new String[N];
        for (int i = 0; i < N; i++) {
            square[i] = reader.readLine();
        }

        reader.close();

        int prev = -1;
        for (int i = 0; i < N && sorted; i++) {
            int val = whatisthat.get(square[0].charAt(i));
            if (prev > val) {
                sorted = false;

            }
            prev = val;
        }
        prev = -1;
        for (int i = 0; i < N && sorted; i++) {
            int val = whatisthat.get(square[i].charAt(0));
            if (prev > val) {
                sorted = false;
            }
            prev = val;
        }

        boolean latin = true;

        for (int i = 0; i < N && latin; i++) {
            HashSet<Integer> hasx = new HashSet<>();
            HashSet<Integer> hasy = new HashSet<>();

            for (int j = 0; j < N && latin; j++) {
                int valx = whatisthat.get(square[i].charAt(j));
                int valy = whatisthat.get(square[j].charAt(i));
                if (hasx.contains(valx)) latin = false;
                if (hasy.contains(valy)) latin = false;
                hasx.add(valx);
                hasy.add(valy);
            }
        }

        if (latin) {
            if (sorted) {
                System.out.println("Reduced");
            } else {
                System.out.println("Latin");
            }
        } else {
            System.out.println("No");
        }
    }
}
