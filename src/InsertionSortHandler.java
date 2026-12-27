public class InsertionSortHandler {

    public static int sort(int[] array) {
        int comparisons = 0;

        for (int i = 1; i < array.length; i++) {
            int key = array[i];
            int j = i - 1;

            while (j >= 0) {
                comparisons++;

                if (array[j] > key) {
                    array[j + 1] = array[j];
                    j--;
                } else {
                    break;
                }
            }

            array[j + 1] = key;
        }

        return comparisons;
    }
}
