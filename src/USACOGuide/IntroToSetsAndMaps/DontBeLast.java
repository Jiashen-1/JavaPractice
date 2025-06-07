package USACOGuide.IntroToSetsAndMaps;

import java.io.*;
import java.util.*;

public class DontBeLast {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("notlast.in"));
        HashMap<String, Integer> cows = new HashMap<>();
        String[] c = {"Bessie", "Elsie", "Daisy", "Gertie", "Maggie", "Annabelle", "Henrietta"};

        int n = Integer.parseInt(reader.readLine());

        for (int i = 0; i < n; i++) {
            StringTokenizer entry = new StringTokenizer(reader.readLine());
            String name = entry.nextToken();
            int amount = Integer.parseInt(entry.nextToken());

            cows.put(name, (cows.get(name) == null ? 0 : cows.get(name)) + amount);
        }

        reader.close();

        for(String co : c) {
            if (!cows.containsKey(co)) {
                System.out.println(co);
                cows.put(co, 0);
            }
        }

        cows.forEach((na, a) -> {
            System.out.println(na + " " + a);
        });

        int min = cows.values().stream().min(Comparator.naturalOrder()).orElse(-1);

        ArrayList<String> mins = new ArrayList<>();

        for (Map.Entry<String, Integer> entry : cows.entrySet()) {
            if (entry.getValue() == min) {
                mins.add(entry.getKey());
            }
        }

        mins.forEach(cows.keySet()::remove);

        int newMin = cows.values().stream().min(Comparator.naturalOrder()).orElse(-1);
        int freq = 0;
        String cow = "";

        for(Map.Entry<String, Integer> v : cows.entrySet()) {
            if (v.getValue() == newMin) {
                freq++;
                cow = v.getKey();
            }
        }

        System.out.println(min);
        System.out.println(newMin);

        PrintWriter writer = new PrintWriter("notlast.out");

        if (freq > 1 || freq == 0) {
            writer.println("Tie");
        } else {
            writer.println(cow);
        }

        writer.close();
    }
}