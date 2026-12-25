import java.util.ArrayList;
import java.util.List;

public class InputHandler {

    public static int[] parseInput(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Please enter at least one number."
            );
        }

        String[] parts = input.trim().split("[,\\s]+");
        List<Integer> numbers = new ArrayList<>();

        for (String part : parts) {
            try {
                numbers.add(Integer.parseInt(part));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(
                    "Invalid integer: " + part
                );
            }
        }

        int[] result = new int[numbers.size()];

        for (int i = 0; i < numbers.size(); i++) {
            result[i] = numbers.get(i);
        }

        return result;
    }
}