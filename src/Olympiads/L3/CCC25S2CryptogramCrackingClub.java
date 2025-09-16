package Olympiads.L3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

public class CCC25S2CryptogramCrackingClub {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String code = reader.readLine();
        int target = Integer.parseInt(reader.readLine());



        int length = Arrays.stream(code.split("[a-z]")).mapToInt(Integer::parseInt).sum();
        int correctTarget = target % length;


    }
}
