package USACOGuide.BasicCompleteSearch;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.StringTokenizer;

public class CowntactTracing {
    private static ArrayList<int[]> interactions;
    private static int[] cows;
    private static int cowNumber;
    private static int timeNumber;

    private static boolean consistent(int startingCow, int k) {
        int[][] currentStatus = new int[cowNumber][2];

        for (int i = 0; i < cowNumber; i++) {
            currentStatus[i][1] = k;
            currentStatus[i][0] = 0;
        }

        currentStatus[startingCow][0] = 1;

        for (int i = 0; i < timeNumber; i++) {
            int[] interaction = interactions.get(i);
            int cow1 = interaction[1];
            int cow2 = interaction[2];

            if (currentStatus[cow1][0] == 1 && currentStatus[cow1][1] > 0) {
                currentStatus[cow1][1]--;

                if (currentStatus[cow2][0] == 1 && currentStatus[cow2][1] > 0) currentStatus[cow2][1]--;

                currentStatus[cow2][0] = 1;
            } else if (currentStatus[cow2][0] == 1 && currentStatus[cow2][1] > 0) {
                currentStatus[cow2][1]--;

                if (currentStatus[cow1][0] == 1 && currentStatus[cow1][1] > 0) currentStatus[cow1][1]--;

                currentStatus[cow1][0] = 1;
            }
        }

        for (int i = 0; i < currentStatus.length; i++) {
            if (currentStatus[i][0] != cows[i]) return false;
        }

        return true;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new FileReader("tracing.in"));
        StringTokenizer nt = new StringTokenizer(in.readLine());
        cowNumber = Integer.parseInt(nt.nextToken());
        timeNumber = Integer.parseInt(nt.nextToken());

        interactions = new ArrayList<>();
        cows = new int[cowNumber];
        ArrayList<Integer> validCows = new ArrayList<>();

        String cowData = in.readLine();

        for (int i = 0; i < cowData.length(); i++) {
            int num = Integer.parseInt(String.valueOf(cowData.charAt(i)));
            cows[i] = num;

            if (num == 1) {
                validCows.add(i);
            }
        }

        for (int i = 0; i < timeNumber; i++) {
            StringTokenizer interaction = new StringTokenizer(in.readLine());
            interactions.add(new int[]{
                    Integer.parseInt(interaction.nextToken()),
                    Integer.parseInt(interaction.nextToken()) - 1,
                    Integer.parseInt(interaction.nextToken()) - 1
            });
        }

        in.close();

        interactions.sort(Comparator.comparingInt(a -> a[0]));

        int min = 500;
        int max = -1;
        int possibleCowsPatientZero = 0;

        for (int infectedCow : validCows) {
            int latestK = -1;
            boolean patientPossible = false;

            for (int k = 0; k <= timeNumber; k++) {
                boolean isConsistent = consistent(infectedCow, k);

                if (isConsistent) {
                    if (latestK == -1) {
                        if (k < min) {
                            min = k;
                        }
                    }

                    latestK = k;
                    patientPossible = true;
                }
            }

            if (patientPossible) possibleCowsPatientZero++;
            max = Math.max(latestK, max);
        }

        PrintWriter writer = new PrintWriter("tracing.out");
        writer.println(possibleCowsPatientZero + " " + min + " " + (max == timeNumber ? "Infinity" : String.valueOf(max)));
        writer.close();
    }
}