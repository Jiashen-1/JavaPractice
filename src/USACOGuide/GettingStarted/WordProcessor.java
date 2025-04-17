package USACOGuide.GettingStarted;

import java.util.*;
import java.io.*;

public class WordProcessor {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("word.in"));
        StringTokenizer nk = new StringTokenizer(reader.readLine());
        String[] essayWords = reader.readLine().split(" ");
        reader.close();
        PrintWriter out = new PrintWriter("word.out");

        int n = Integer.parseInt(nk.nextToken());
        int k = Integer.parseInt(nk.nextToken());
        ArrayList<String> curr = new ArrayList<>();

        for (String word : essayWords) {
            int count = curr.stream().mapToInt(String::length).sum();
            if (count + word.length() > k) {
                out.println(String.join(" ", curr));
                curr.clear();
                curr.add(word);
            } else {
                curr.add(word);
            }
        }

        if (!curr.isEmpty()) {
            out.println(String.join(" ", curr));
        }
        out.close();
    }
}

