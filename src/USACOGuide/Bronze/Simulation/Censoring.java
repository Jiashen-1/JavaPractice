package USACOGuide.Bronze.Simulation;

import java.util.*;
import java.io.*;

public class Censoring {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("censor.in"));//new InputStreamReader(System.in));
        String first = reader.readLine();
        String sub = reader.readLine();
        StringBuilder a = new StringBuilder();

        for(int i = 0; i < first.length(); i++){
            a.append(first.charAt(i));
            boolean bob = (a.substring(Math.max(0, a.length() - sub.length() - 1), a.length() - 1).equals(sub));
            while (bob){
                a.replace(a.length() - sub.length() - 1, a.length()-1, "");
                bob = (a.substring(Math.max(0, a.length() - sub.length() - 1), a.length() - 1).equals(sub));
            }
        }

        PrintWriter writer = new PrintWriter("censor.out");
        writer.println(a.toString());
        writer.close();
    }
}
