import java.util.Arrays;

public class CoordinatorHandler {

    public static synchronized void updateThreadStatus(
            String threadName, String status) {

        System.out.println(threadName + ": " + status);

    }
    public static void coordinate(int[] array)
            throws InterruptedException {

        int[][] halves = new int[2][];
        updateThreadStatus("splitThread", "Waiting");
        Thread splitThread = new Thread(() -> {
            updateThreadStatus("splitThread", "Running");

            try {
                int[][] result = SplitHandler.split(array);

                halves[0] = result[0];
                halves[1] = result[1];

                updateThreadStatus("splitThread", "Completed");

            } catch (Exception e) {
                updateThreadStatus("splitThread", "Failed");
            }
        });

        System.out.println("Before start: " + splitThread.getState());

        splitThread.start();

        System.out.println("After start: " + splitThread.getState());

        splitThread.join();
        if (halves[0] == null || halves[1] == null) {
            throw new IllegalStateException("Array splitting failed");
        }

        System.out.println("After join: " + splitThread.getState());

        System.out.println("Left: " + Arrays.toString(halves[0]));

        System.out.println("Right: " + Arrays.toString(halves[1]));

        updateThreadStatus("insertionThread", "Waiting");
        updateThreadStatus("bubbleThread", "Waiting");

        Thread insertionThread = new Thread(() -> {
            updateThreadStatus("insertionThread", "Running");

            try {
                System.out.println("Insertion thread working");
                updateThreadStatus("insertionThread", "Completed");
            } catch (Exception e) {
                updateThreadStatus("insertionThread", "Failed");
            }
        });

        Thread bubbleThread = new Thread(() -> {
            updateThreadStatus("bubbleThread", "Running");

            try {
                System.out.println("Bubble thread working");
                updateThreadStatus("bubbleThread", "Completed");
            } catch (Exception e) {
                updateThreadStatus("bubbleThread", "Failed");
            }
        });

insertionThread.start();
bubbleThread.start();

insertionThread.join();
bubbleThread.join();

System.out.println("Insertion state: " + insertionThread.getState());

System.out.println("Bubble state: " + bubbleThread.getState());

        updateThreadStatus("mergeThread", "Waiting");

        Thread mergeThread = new Thread(() -> {
            updateThreadStatus("mergeThread", "Running");

            try {
                System.out.println("Merge thread working");
                updateThreadStatus("mergeThread", "Completed");
            } catch (Exception e) {
                updateThreadStatus("mergeThread", "Failed");
            }
        });

        mergeThread.start();
        mergeThread.join();

        updateThreadStatus("verificationThread", "Waiting");

        Thread verificationThread = new Thread(() -> {
            updateThreadStatus("verificationThread", "Running");

            try {
                System.out.println("Verification thread working");
                updateThreadStatus("verificationThread", "Completed");
            } catch (Exception e) {
                updateThreadStatus("verificationThread", "Failed");
            }
        });

verificationThread.start();
verificationThread.join();

    }
}