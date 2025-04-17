package USACOGuide.GettingStarted;
import java.util.*;
import java.io.*;

public class DoYouKnowYourABCs {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer inputs = new StringTokenizer(reader.readLine());

        ArrayList<Integer> data = new ArrayList<>();

        while (inputs.hasMoreTokens()) {
            data.add(Integer.parseInt(inputs.nextToken()));
        }

        data.sort(Integer::compareTo);

        int abc = Collections.max(data);
        data.remove((Object) abc);
        int a = Collections.min(data);
        data.remove((Object) a);
        int b = Collections.min(data);
        data.remove((Object) b);
        int aPlusb = a+b;
        data.remove((Object) aPlusb);
        int c = Collections.min(data);
        data.remove((Object) c);
        System.out.println(a + " " + b + " " + c);
    }
}
