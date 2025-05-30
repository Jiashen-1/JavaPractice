package USACOGuide.CompleteSearchWithRecursion;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

class RequirementCheckerData {
    public boolean meetsRequirements;
    public int sum;

    public RequirementCheckerData(boolean meetsRequirements, int sum) {
        this.meetsRequirements = meetsRequirements;
        this.sum = sum;
    }
}

public class AirCownditioning2 {
    private static ArrayList<int[]> cows;
    private static ArrayList<int[]> conditioners;
    private static int numberOfConditioners;
    private static final Set<ArrayList<Integer>> viewed = new HashSet<>();

    private static RequirementCheckerData meetsRequirements(ArrayList<Integer> currentConditioners) {
        int[] changes = new int[100];
        int sum = 0;

        for (int conditionerIndex : currentConditioners) {
            int[] conditioner = conditioners.get(conditionerIndex);
            int a = conditioner[0];
            int b = conditioner[1];

            for (int i = a - 1; i < b; i++) {
                changes[i] += conditioner[2];
            }

            sum += conditioner[3];
        }

        for (int[] cow : cows) {
            int s = cow[0];
            int t = cow[1];

            for (int i = s - 1; i < t; i++) {
                if (changes[i] < cow[2])
                    return new RequirementCheckerData(false, sum);
            }
        }

        return new RequirementCheckerData(true, sum);
    }

    private static int countConditioners(ArrayList<Integer> currentConditioners) {
        RequirementCheckerData oldResult = meetsRequirements(currentConditioners);

        if (oldResult.meetsRequirements) {
            return oldResult.sum;
        } else {
            int min = Integer.MAX_VALUE;

            currentConditioners.sort(Comparator.naturalOrder());

            if(viewed.contains(currentConditioners)) {
                return Integer.MAX_VALUE;
            }

            viewed.add(currentConditioners);

            for (int i = 0; i < numberOfConditioners; i++) {
                if(!currentConditioners.contains(i)) {
                    ArrayList<Integer> newA = new ArrayList<>(currentConditioners);
                    newA.add(i);
                    min = Math.min(countConditioners(newA), min);
                }
            }

            return min;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer nAndM = new StringTokenizer(reader.readLine());
        int numberOfCows = Integer.parseInt(nAndM.nextToken());
        conditioners = new ArrayList<>();
        numberOfConditioners = Integer.parseInt(nAndM.nextToken());

        cows = new ArrayList<>();

        for (int i = 0; i < numberOfCows; i++) {
            StringTokenizer data = new StringTokenizer(reader.readLine());
            int s = Integer.parseInt(data.nextToken());
            int t = Integer.parseInt(data.nextToken());
            int c = Integer.parseInt(data.nextToken());

            cows.add(new int[]{s,t,c});
        }

        for (int i = 0; i < numberOfConditioners; i++) {
            StringTokenizer data = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(data.nextToken());
            int b = Integer.parseInt(data.nextToken());
            int p = Integer.parseInt(data.nextToken());
            int m = Integer.parseInt(data.nextToken());

            conditioners.add(new int[]{a,b,p,m});
        }

        System.out.println(countConditioners(new ArrayList<>()));
    }
}