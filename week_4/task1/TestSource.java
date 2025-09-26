public class TestSource {
    public static void main(String[] args) {
        // Correctly paired symbols
        int[] numbers = {1, 2, 3, 4};
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }

        // Incorrectly paired symbols (uncomment to test error detection)
        // if (numbers.length > 0) {
        //     System.out.println("Length is positive";
        // }

        // Nested correct symbols
        String text = "Hello (world [from {Java}])";

        // Example of incorrect overlapping symbols (illegal)
        // String wrong = "(a{b)}";
    }
}
