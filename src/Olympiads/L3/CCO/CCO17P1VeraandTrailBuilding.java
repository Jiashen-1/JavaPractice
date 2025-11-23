package Olympiads.L3.CCO;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

/*
static int[] choose = new int[9999];

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int k = Integer.parseInt(reader.readLine());

        for (int i = 2; i <= 10000; i++) {
            choose[i - 2] = (i*(i-1))/2;
        }

        ArrayList<Integer> result = find(k);

        int edgeCount = 0;
        int vertexCount = 0;

        for (int chooseValue : result) {
            edgeCount += chooseValue * 2 - 2 + 1;
            vertexCount += chooseValue;
        }

        edgeCount--;
        int curr = 1;

        System.out.println(vertexCount + " " + edgeCount);

        for (int i = 0; i < result.size(); i++) {
            int chooseValue = result.get(i);
            int endValue = chooseValue + curr - 1;

            for (int j = curr; j < endValue; j++) {
                System.out.println(j + " " + (j + 1));
                System.out.println((j + 1) + " " + (j));
                curr++;
            }

            if (i != result.size() - 1) {
                System.out.println(curr + " " + (curr + 1));
            }

            curr++;
        }
    }

    static ArrayList<Integer> find(int n) {
        int sum = n;
        ArrayList<Integer> nums = new ArrayList<>();
        while (sum > 0) {
            for (int i = 9998; i >= 0; i--) {
                if (sum - choose[i] >= 0) {
                    sum -= choose[i];
                    nums.add(i + 2);
                    break;
                }
            }
        }

        return nums;
    }
 */

public class CCO17P1VeraandTrailBuilding {
    static int[] choose = new int[4999];

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int k = Integer.parseInt(reader.readLine());

        for (int i = 2; i <= 5000; i++) {
            choose[i - 2] = (i*(i-1))/2;
        }

        ArrayList<Integer> result = find(k);

        int edgeCount = 0;
        int vertexCount = 0;

        for (int chooseValue : result) {
            edgeCount += chooseValue + 1;
            vertexCount += chooseValue;
        }

        edgeCount--;
        int curr = 1;
        System.out.println(vertexCount + " " + edgeCount);
        for (int i = 0; i < result.size(); i++) {
            int chooseValue = result.get(i);
            int endValue = chooseValue + curr - 1;
            int oldCurr = curr;

            for (int j = curr; j < endValue; j++) {
                System.out.println(j + " " + (j + 1));
                curr++;
            }

            if (i != result.size() - 1) {
                System.out.println(curr + " " + (curr + 1));
            }
            System.out.println(curr + " " + oldCurr);

            curr++;
        }
    }

    static ArrayList<Integer> find(int n) {
        int sum = n;
        ArrayList<Integer> nums = new ArrayList<>();
        while (sum > 0) {
            for (int i = 4998; i >= 0; i--) {
                if (sum - choose[i] >= 0) {
                    sum -= choose[i];
                    nums.add(i + 2);
                    break;
                }
            }
        }

        return nums;
    }
}
