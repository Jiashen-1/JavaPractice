package USACOGuide.GettingStarted;
import java.io.*;

public class WeirdAlgorithm {
    public static void main(String[] args) throws IOException {
        BufferedReader a = new BufferedReader(new InputStreamReader(System.in));

        long num = Long.parseLong(a.readLine());
        System.out.print(num);
        while (num != 1) {
            num = num % 2 == 0 ? num / 2 : num * 3+1;

            System.out.print(" " + num);
        }
    }
}
