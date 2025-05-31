package USACOGuide.CompleteSearchWithRecursion;

import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.StringTokenizer;

public class LivestockLineup {
    private static final ArrayList<String> cows = new ArrayList<>();
    private static ArrayList<String[]> restrictions;
    private static PrintWriter writer;

    private static boolean generate(ArrayList<String> before) {
        if (before.size() == 8) {
            for(String[] restriction : restrictions) {
                int first = before.indexOf(restriction[0]);
                int second = before.indexOf(restriction[1]);

                if(!(first == second + 1 || first == second - 1))
                    return false;
            }

            before.forEach(n -> writer.println(n));
            writer.close();

            return true;
        } else {
            boolean result = false;

            for (String i : cows) {
                if (!before.contains(i)) {
                    ArrayList<String> newBefore = new ArrayList<>(before);
                    newBefore.add(i);
                    if (generate(newBefore)) {
                        result = true;
                        break;
                    }
                }
            }

            return result;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("lineup.in"));
        int n = Integer.parseInt(reader.readLine());
        restrictions = new ArrayList<>();
        writer = new PrintWriter("lineup.out");

        for (int i = 0; i < n; i++) {
            String restriction = reader.readLine();
            StringTokenizer cowData = new StringTokenizer(restriction.replace(" must be milked beside ", " "));
            restrictions.add(new String[]{cowData.nextToken(), cowData.nextToken()});
        }

        cows.add("Bessie");
        cows.add("Beatrice");
        cows.add("Buttercup");
        cows.add("Belinda");
        cows.add("Bella");
        cows.add("Blue");
        cows.add("Betsy");
        cows.add("Sue");

        cows.sort(Comparator.naturalOrder());

        generate(new ArrayList<>());
    }
}