package USACOGuide.CompleteSearchWithRecursion;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class CreatingStringsI {
    private static final Set<String> generations = new HashSet<>();
    private static int n;

    private static void generate(String curr, ArrayList<Character> available, char prev) {

        if (prev != '1') {
            available.remove((Object) prev);
        }

        if (curr.length() == n) {
            generations.add(curr);
            return;
        }

        for (char i : available) {
            generate(curr + i, new ArrayList<>(available), i);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String s = reader.readLine();

        n = s.length();
        ArrayList<Character> av = new ArrayList<>();

        for (int i = 0; i < s.length(); i++) {
            av.add(s.charAt(i));
        }

        generate("", av, '1');
        System.out.println(generations.size());
        generations.stream().sorted().forEach(System.out::println);
    }
}