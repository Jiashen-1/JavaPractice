import java.io.*;
import java.lang.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine());

    }
}

class Cow {
    public String dir;
    public int x;
    public int y;

    public Cow(String dir, int x, int y) {
        this.dir = dir;
        this.x = x;
        this.y = y;
    }

    public int distanceTo(int x1, int y1) {
        return Math.abs(x1 - x) + Math.abs(y1 - y);
    }

    public boolean mayCollide(Cow other) {
        String dirOther = other.dir;
        int xOther = other.x;
        int yOther = other.y;
        //North and South and same x
        //East and West and same y
        //North and East: x2 <= x1 and y2 >= y1
        //North and West: x2 >= x1 and y2 >= y1
        //South and East: x2 <= x1 and y2 <= y1
        //South and West: x2 >= x1 and y2 <= y1

        if (
                (dirOther.equals("N") && dir.equals("S") && xOther == x) ||
                (dirOther.equals("S") && dir.equals("N") && xOther == x) ||
                (dirOther.equals("E") && dir.equals("W") && yOther == y) ||
                (dirOther.equals("W") && dir.equals("E") && yOther == y) ||
        ) {
            return true;
        };

        return false;
    }}
