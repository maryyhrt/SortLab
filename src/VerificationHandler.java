import java.util.Arrays;

public class VerificationHandler {

    private int[] originalArray;
    private int[] finalArray;
    private long startTime;
    private long elapsedTime;
    private boolean isSorted;

    public VerificationHandler(int[] originalArray, int[] finalArray) {

        this.originalArray = Arrays.copyOf(
                originalArray, originalArray.length);

        this.finalArray = finalArray;
        this.isSorted = false;
    }

    public void verifySorting() {

        isSorted = checkAscendingOrder() && checkSameElements();

        if (isSorted) {
            System.out.println("Verification Successful!");
        } else {
            System.out.println("Verification Failed!");
        }

        calculateElapsedTime();
    }

    private boolean checkAscendingOrder() {

        if (finalArray == null ||
                finalArray.length != originalArray.length) {
            return false;
        }

        for (int i = 0; i < finalArray.length - 1; i++) {

            if (finalArray[i] > finalArray[i + 1]) {
                return false;
            }
        }

        return true;
    }

    private boolean checkSameElements() {

        int[] first = Arrays.copyOf(
                originalArray, originalArray.length);

        int[] second = Arrays.copyOf(
                finalArray, finalArray.length);

        Arrays.sort(first);
        Arrays.sort(second);

        return Arrays.equals(first, second);
    }

    public boolean isSorted() {
        return isSorted;
    }

    public void startTimer() {
        startTime = System.currentTimeMillis();
    }

    public void calculateElapsedTime() {
        elapsedTime = System.currentTimeMillis() - startTime;
    }

    public long getElapsedTime() {
        return elapsedTime;
    }
}