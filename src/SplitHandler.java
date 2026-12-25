import java.util.Arrays;

public class SplitHandler {

    public static int[][] split(int[] array) {

        int mid = array.length / 2;

        int[] left = Arrays.copyOfRange(array, 0, mid);

        int[] right = Arrays.copyOfRange(array, mid, array.length);

        return new int[][] {left, right};

    }
}