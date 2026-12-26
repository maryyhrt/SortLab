import java.util.Arrays;

public class SplitHandler {

    private int[] firstHalf;
    private int[] secondHalf;

    public void splitArray(int[] numbers) {
        int mid = numbers.length / 2;

        firstHalf = Arrays.copyOfRange(numbers, 0, mid);

        secondHalf = Arrays.copyOfRange(
                numbers, mid, numbers.length);
    }

    public int[] getFirstHalf() {
        return firstHalf;
    }

    public int[] getSecondHalf() {
        return secondHalf;
    }

    public static int[][] split(int[] array) {
        SplitHandler handler = new SplitHandler();
        handler.splitArray(array);

        return new int[][] {
                handler.getFirstHalf(),
                handler.getSecondHalf()
        };
    }
}