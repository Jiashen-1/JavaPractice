package Olympiads.L3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.stream.Collectors;

public class CCC25S2CryptogramCrackingClub {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String code = reader.readLine();
        long target = Long.parseLong(reader.readLine());
        long[] lengths = Arrays.stream(code.split("[a-z]")).mapToLong((a) -> {
            if (a.isEmpty()) {
                return 0;
            } else {
                return Long.parseLong(a);
            }
        }).toArray();

        String[] chars = code.split("[0-9]+");

        long length = Arrays.stream(lengths).sum();
        long left = target % length;
        //System.out.println(left);

        long s = 0;

        for (int i = 1; i < lengths.length; i++) {
            if (s + lengths[i] > left) {
                System.out.println(chars[i-1]);
                break;
            } else if (s + lengths[i] == left) {
                System.out.println(chars[i]);
                break;
            }
            else {
                s += lengths[i];
            }
        }
    }
}
