package USACOGuide.BasicCompleteSearch;

import java.io.*;
import java.lang.*;
import java.util.*;

public class WhyDidTheCowCrossTheRoad2 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("circlecross.in"));//new InputStreamReader(System.in));
        String data = reader.readLine();
        reader.close();

        int count = 0;

        for (char i = 'A'; i < 'Z'; i++) {
            int iloc1 = data.indexOf(i);
            int iloc2 = data.lastIndexOf(i);

            for (char j = (char) (i + 1); j <= 'Z'; j++) {
                int jloc1 = data.indexOf(j);
                int jloc2 = data.lastIndexOf(j);

                char next = 0;
                int counter = 0;

                for (int k = 0; k < 52; k++) {
                    char at = data.charAt(k);

                    if (next == 0 && (at == j || at == i)) {
                        next = at == j ? i : j;
                        counter++;
                        continue;
                    }

                    if (at == j && next == j) {
                        next = i;
                        counter++;
                    } else if (at == j) break;

                    if (at == i && next == i) {
                        next = j;
                        counter++;
                    } else if (at == i) break;

                    if (counter == 4) {
                        count++;
                        break;
                    }
                }
            }
        }

        System.out.println(count);
        PrintWriter writer = new PrintWriter("circlecross.out");
        writer.println(count);
        writer.close();
    }
}