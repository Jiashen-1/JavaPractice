package USACOGuide.IntroToSetsAndMaps;

import java.io.*;
import java.util.HashSet;
import java.util.Set;

public class WhereAmI {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("whereami.in"));
        int n = Integer.parseInt(reader.readLine());
        String mailboxes = reader.readLine();
        int min = 500;
        for (int i = 1; i <= mailboxes.length(); i++) {
            Set<String> d = new HashSet<>();
            boolean a = true;
            for (int j = 0; j < mailboxes.length() - i + 1; j++) {
                String sub = mailboxes.substring(j, j + i);
                System.out.println(sub);

                if (d.contains(sub)) {
                    a = false;
                    break;
                } else {
                    d.add(sub);
                }
            }

            if (a) {
                min = i;
                break;
            }
        }

        PrintWriter writer = new PrintWriter("whereami.out");
        writer.println(min);
        writer.close();
    }
}