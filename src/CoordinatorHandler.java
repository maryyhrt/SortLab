import java.util.Arrays;

public class CoordinatorHandler {

    public static void coordinate(int[] array)
            throws InterruptedException {

        int[][] halves = new int[2][];

        Thread splitThread = new Thread(() -> {

            int[][] result = SplitHandler.split(array);

            halves[0] = result[0];
            halves[1] = result[1];

        });

        System.out.println("Before start: " + splitThread.getState());

        splitThread.start();

        System.out.println("After start: " + splitThread.getState());

        splitThread.join();

        System.out.println("After join: " + splitThread.getState());

        System.out.println("Left: " + Arrays.toString(halves[0]));

        System.out.println("Right: " + Arrays.toString(halves[1]));

Thread insertionThread = new Thread(() -> {
    System.out.println("Insertion thread working");
});

Thread bubbleThread = new Thread(() -> {
    System.out.println("Bubble thread working");
});

insertionThread.start();
bubbleThread.start();

insertionThread.join();
bubbleThread.join();

System.out.println("Insertion state: " + insertionThread.getState());

System.out.println("Bubble state: " + bubbleThread.getState());

Thread mergeThread = new Thread(() -> {
    System.out.println("Merge thread working");
});

mergeThread.start();
mergeThread.join();

Thread verificationThread = new Thread(() -> {
    System.out.println("Verification thread working");
});

verificationThread.start();
verificationThread.join();

    }
}