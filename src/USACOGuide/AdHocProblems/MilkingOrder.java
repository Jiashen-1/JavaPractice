package USACOGuide.AdHocProblems;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.StringTokenizer;

public class MilkingOrder {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("milkorder.in"));
        PrintWriter writer = new PrintWriter("milkorder.out");

        StringTokenizer nmk = new StringTokenizer(reader.readLine());
        int n = Integer.parseInt(nmk.nextToken());
        int m = Integer.parseInt(nmk.nextToken());
        int k = Integer.parseInt(nmk.nextToken());

        ArrayList<Integer> order = new ArrayList<>();
        StringTokenizer orderT = new StringTokenizer(reader.readLine());
        for (int i = 0; i < m; i++) {
            order.add(Integer.parseInt(orderT.nextToken()));
        }

        int[] position = new int[n];
        HashMap<Integer, Integer> posInitiated = new HashMap<>();

        for (int i = 0; i < k; i++) {
            StringTokenizer cpT = new StringTokenizer(reader.readLine());
            int c = Integer.parseInt(cpT.nextToken());
            int p = Integer.parseInt(cpT.nextToken());
            position[p - 1] = c;

            posInitiated.put(c, p);

            if (c == 1) {
                writer.println(p);
                writer.close();
                return;
            }
        }

        reader.close();

        //set 1 to each position

        for (int i = 0; i < n; i++) {
            if (position[i] == 0) {
                int[] positionClone = position.clone();
                positionClone[i] = 1;
                boolean badOne = false;

                int next = 0;
                int prevInd = -1;

                while (next <= order.size() - 1) {
                    int temp = next;

                    if (posInitiated.containsKey(order.get(next))) {
                        prevInd = posInitiated.get(order.get(next)) - 1;
                        next++;
                        continue;
                    } else if (order.get(next) == 1) {
                        next++;
                        continue;
                    }

                    for (int j = prevInd + 1; j < n; j++) {
                        if (positionClone[j] == 0) {
                            positionClone[j] = order.get(next);
                            prevInd = j;
                            next++;
                            break;
                        }
                    }

                    if (next == temp) {
                        badOne = true;
                        break;
                    }
                }

                if (badOne) {
                    continue;
                }

                System.out.println(Arrays.toString(positionClone));

                int nextToCheck = 0;

                for (int j = 0; j < n; j++) {
                    if (nextToCheck == order.size()) break;

                    if (order.get(nextToCheck) == positionClone[j]) {
                        nextToCheck++;
                    }
                }

                if (nextToCheck == order.size()) {
                    writer.println(i + 1);
                    writer.close();
                    return;
                }
            }
        }
    }
}