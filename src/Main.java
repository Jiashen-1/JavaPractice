import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(-1 / 100); // should be -1, but is 0
        System.out.println(Math.floorDiv(2, -3)); // correct
    }
}