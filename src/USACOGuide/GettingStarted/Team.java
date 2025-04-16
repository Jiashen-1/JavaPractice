package USACOGuide.GettingStarted;

import java.io.*;
import java.util.StringTokenizer;

public class Team {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine());
        int count = 0;
        for (int i = 0; i < n; i++) {
            StringTokenizer a = new StringTokenizer(reader.readLine());
            int b = Integer.parseInt(a.nextToken());
            int c = Integer.parseInt(a.nextToken());
            int d = Integer.parseInt(a.nextToken());

            if (b+c+d >= 2) {
                count++;
            }
        }

        System.out.println(count);

        reader.close();
    }
}
