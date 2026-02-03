package Olympiads.L3.CCC;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class CCC22J3 {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String s = reader.readLine();
        String[] strings = s.split("[+-]");
        String[] signs = s.split("[0-9A-Z]+");

        String last = strings[0];
        for (int i = 1; i < strings.length - 1; i++) {
            int num = Integer.parseInt(strings[i].replaceFirst("[A-Z]+", ""));
            String r = strings[i].replaceFirst("[0-9]+", "");
            if (signs[i].equals("+")) System.out.println(last + " tighten " + num);
            else System.out.println(last + " loosen " + num);
            last = r;
        }
        if (signs[signs.length - 1].equals("+")) System.out.println(last + " tighten " + strings[strings.length - 1]);
        else System.out.println(last + " loosen " + strings[strings.length - 1]);
    }
}
