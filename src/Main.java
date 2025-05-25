import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.StringTokenizer;

public class Main {
    private static ArrayList<int[]> interactions;
    private static int[] cows;
    private static int cowNumber;

    private static boolean consistent(int startingCow, int k) {
        int[] currentStatus = new int[cowNumber];

        for (int i = 0; i < cowNumber; i++) {
            currentStatus[i] = k;
        }



        return true;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new FileReader("tracing.in"));
        StringTokenizer nt = new StringTokenizer(in.readLine());
        cowNumber = Integer.parseInt(nt.nextToken());
        int timeNumber = Integer.parseInt(nt.nextToken());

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
                Integer.parseInt(interaction.nextToken()),
                Integer.parseInt(interaction.nextToken())
            });
        }

        Comparator<int[]> sorter = new Comparator<int[]>() {
            @Override
            public int compare(int[] ints, int[] t1) {
                return Integer.compare(ints[0], t1[0]);
            }
        };

        interactions.sort(sorter);

        for (int infectedCow : validCows) {
            int latestK;

            for (int k = 0; k <= timeNumber; k++) {

            }
        }
    }
}

