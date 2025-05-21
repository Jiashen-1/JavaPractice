package USACOGuide.BasicCompleteSearch;

import java.io.*;
import java.lang.*;
import java.util.*;

class triad {
    public String one;
    public String two;
    public String three;

    public triad(String one, String two, String three) {
        this.one = one;
        this.two = two;
        this.three = three;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof triad) {
            triad trad = (triad) obj;
            return this.one.equals(trad.one) && this.two.equals(trad.two) && this.three.equals(trad.three);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(one, two, three);
    }
}

public class BovineGenomicsHard {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("cownomics.in"));//new InputStreamReader(System.in));
        StringTokenizer nm = new StringTokenizer(reader.readLine());
        int n = Integer.parseInt(nm.nextToken());
        int m = Integer.parseInt(nm.nextToken());
        ArrayList<String> yot = new ArrayList<>();
        ArrayList<String> not = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            yot.add(reader.readLine());
        }

        for (int i = 0; i < n; i++) {
            not.add(reader.readLine());
        }

        reader.close();

        int count = 0;
        for (int i = 0; i < m - 2; i++) {
            for (int j = i + 1; j < m - 1; j++) {
                for (int k = j + 1; k < m; k++) {
                    HashSet<triad> triads1 = new HashSet<>();
                    HashSet<triad> triads2 = new HashSet<>();

                    for (int l = 0; l < n; l++) {
                        triads1.add(new triad(
                                String.valueOf(yot.get(l).charAt(i)),
                                String.valueOf(yot.get(l).charAt(j)),
                                String.valueOf(yot.get(l).charAt(k))
                        ));
                    }

                    for (int l = 0; l < n; l++) {
                        triads2.add(new triad(
                                String.valueOf(not.get(l).charAt(i)),
                                String.valueOf(not.get(l).charAt(j)),
                                String.valueOf(not.get(l).charAt(k))
                        ));
                    }

                    triads1.retainAll(triads2);

                    if (triads1.isEmpty()) {
                        count++;
                    }
                }
            }
        }

        PrintWriter writer = new PrintWriter("cownomics.out");
        writer.println(count);
        writer.close();
    }
}

