package USACOGuide.GreedyAlgorithms;

import java.io.*;
import java.util.StringTokenizer;

public class MadScientist {
    public static void main(String[] args) throws IOException {
        PrintWriter writer = new PrintWriter("breedflip.out");
        int n = p(r());

        String a = r();
        String b = r();

        int count = 0;

        for (int i = 0; i < a.length(); i++) {
            // if there is conflict!
            if (b.charAt(i) != a.charAt(i)) {
                // go until it is not conflict
                for (int j = i; j < a.length(); j++) {
                    if (j == a.length() - 1 || b.charAt(j + 1) == a.charAt(j + 1)) {
                        i = j;
                        count++;
                        System.out.println("new at " + j);
                        break;

                    }
                }
            }
        }

        writer.println(count);
        writer.close();
    }

    static BufferedReader reader;

    static {
        try {
            reader = new BufferedReader(new FileReader("breedflip.in"));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public MadScientist() throws FileNotFoundException {}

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