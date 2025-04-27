package USACOGuide.Bronze.Simulation;

import java.util.*;
import java.io.*;

public class BlockGame {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("blocks.in"));//new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine());
        HashMap<String, Integer> freq = new HashMap<>();
        for(int i = 0; i < 26; i++) {
            String letter = String.valueOf("abcdefghijklmnopqrstuvwxyz".charAt(i));
            freq.put(letter, 0);
        }

        for(int i = 0; i < n; i++) {
            StringTokenizer words = new StringTokenizer(reader.readLine());
            String first = words.nextToken();
            String second = words.nextToken();

            HashMap<String, Integer> freq1 = new HashMap<>();
            for(int j = 0; j < first.length(); j++) {
                String letter = String.valueOf(first.charAt(j));
                if (freq1.containsKey(letter)) {
                    freq1.put(letter, freq1.get(letter) + 1);
                } else {
                    freq1.put(letter, 1);
                }
            }

            HashMap<String, Integer> freq2 = new HashMap<>();
            for(int j = 0; j < second.length(); j++) {
                String letter = String.valueOf(second.charAt(j));
                if (freq2.containsKey(letter)) {
                    freq2.put(letter, freq2.get(letter) + 1);
                } else {
                    freq2.put(letter, 1);
                }
            }

            freq1.forEach((String a, Integer b) -> {
                if (!freq2.containsKey(a) || freq2.get(a) <= b) {
                    freq.put(a, freq.get(a) + b);
                    System.out.println(a + "_" + b);
                }
            });
            freq2.forEach((String a, Integer b) -> {
                if (!freq1.containsKey(a) || freq1.get(a) < b) {
                    System.out.println(a + "_" + b);
                    freq.put(a, freq.get(a) + b);
                }
            });
        }

        PrintWriter writer = new PrintWriter("blocks.out");
        freq.forEach((String a, Integer b) -> {
            writer.println(b);
        });
        writer.close();
    }
}