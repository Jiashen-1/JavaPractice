package USACOGuide.GreedyAlgorithms;

import java.io.*;
import java.util.*;

public class OutOfPlace {
    static ArrayList<Integer> heights;

    private static int findUnsorted() {
        if (heights.get(0) > heights.get(1)) {
            return 0;
        }

        for (int i = 1; i < heights.size(); i++) {
            if (heights.get(i) < heights.get(i - 1)) {
                return i;
            }
        }

        return -1;
    }


    public static void main(String[] args) throws IOException {
        PrintWriter writer = new PrintWriter("outofplace.out");
        int n = p(r());
        heights = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int h = p(r());
            heights.add(h);
        }

        ArrayList<Integer> sorted = new ArrayList<>(heights);
        sorted.sort(Comparator.naturalOrder());

        int isSorted = findUnsorted();

        if (isSorted == -1) {
            writer.println(0);
            writer.close();
            return;
        }

        int count = -1;

        for (int i = 0; i < sorted.size(); i++) {
            System.out.println(sorted.get(i));
            if ((int) sorted.get(i) != heights.get(i)) {
                count++;
            }
        }

        writer.println(count);
        writer.close();
        return;
    }

    static BufferedReader reader;

    static {
        try {
            reader = new BufferedReader(new FileReader("outofplace.in"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public OutOfPlace() throws Exception {}

    public static String r() throws IOException { // quick read
        return reader.readLine();
    }

    public static int p(String n) { // quick parse
        return Integer.parseInt(n);
    }

    public static StringTokenizer s(String a) { // quick tokenize
        return new StringTokenizer(a);
    }
}