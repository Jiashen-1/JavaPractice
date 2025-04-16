package USACOGuide.GettingStarted;
import java.io.*;

public class Watermelon {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        long in = Long.parseLong(reader.readLine());

        System.out.println(in % 2 == 0 && in > 2 ? "YES" : "NO");
    }
}
