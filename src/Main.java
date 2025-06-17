import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {

        PrintWriter writer = new PrintWriter("taming.out");


    }

    static BufferedReader reader;

    static {
        try {
            reader = new BufferedReader(new FileReader("taming.in"));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public Main() throws FileNotFoundException {}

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