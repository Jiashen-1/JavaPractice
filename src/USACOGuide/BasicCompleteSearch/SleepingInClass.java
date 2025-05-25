package USACOGuide.BasicCompleteSearch;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class SleepingInClass {
    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(in.readLine());

        for (int cases = 0; cases < t; cases++) {
            int n = Integer.parseInt(in.readLine());
            int[] numbers = Arrays.stream(in.readLine().split(" ")).mapToInt(Integer::parseInt).toArray();
            int sum = Arrays.stream(numbers).sum();
            boolean said = false;

            if (sum == 0) {
                System.out.println(0);
                continue;
            }

            for (int i = 1; i <= sum; i++) {
                if (sum % i == 0) {
                    boolean yes = true;
                    int sums = 0;

                    for (int j : numbers) {
                        sums += j;
                        if (sums > i) {
                            yes = false;
                            break;
                        } else if (sums == i) {
                            sums = 0;
                        }
                    }

                    if (yes) {
                        System.out.println(n - sum/i);
                        said = true;
                        break;
                    }
                }
            }

            if (!said) {
                System.out.println(n - 1);
            }
        }
    }
}

