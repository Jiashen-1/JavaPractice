package ArrayPractice;
import java.util.Arrays;

public class MissingInArray {
    public static int missingNumber(int[] arr) {
        long range = arr.length + 1;
        long sum = Arrays.stream(arr).sum();
        long sumsum = (range*(range+1))/2;
        return (int) (sumsum-sum);

    }
}
