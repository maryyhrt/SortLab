public class MergeHandler {

    private int[] finalArray;

    public void mergeArrays(int[] firstHalf, int[] secondHalf) {

        finalArray = new int[firstHalf.length + secondHalf.length];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < firstHalf.length && j < secondHalf.length) {

            if (firstHalf[i] <= secondHalf[j]) {
                finalArray[k] = firstHalf[i];
                i++;
            } else {
                finalArray[k] = secondHalf[j];
                j++;
            }

            k++;
        }

        while (i < firstHalf.length) {
            finalArray[k] = firstHalf[i];
            i++;
            k++;
        }

        while (j < secondHalf.length) {
            finalArray[k] = secondHalf[j];
            j++;
            k++;
        }
    }

    public int[] getFinalArray() {
        return finalArray;
    }
}