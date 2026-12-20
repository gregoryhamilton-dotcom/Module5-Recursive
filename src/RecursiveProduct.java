import java.util.Scanner;

public class RecursiveProduct {

    // Recursively prompts the user for totalNeeded numbers and stores them in an array
    public static double[] collectNumbers(Scanner scanner, int currentIndex, int totalNeeded) {
        // Base case: all required numbers have been collected
        if (currentIndex == totalNeeded) {
            return new double[totalNeeded];
        }

        double num;
        while (true) {
            System.out.print("Enter number " + (currentIndex + 1) + " of " + totalNeeded + ": ");
            if (scanner.hasNextDouble()) {
                num = scanner.nextDouble();
                break;
            } else {
                System.out.println("Invalid input. Please enter a valid number.");
                scanner.next(); // Clear invalid token
            }
        }

        // Recursive case: populate the rest of the array first, then place num at currentIndex
        double[] numbers = collectNumbers(scanner, currentIndex + 1, totalNeeded);
        numbers[currentIndex] = num;
        return numbers;
    }

    // Recursively calculates the product of all elements in the array
    public static double multiplyRecursive(double[] numbers, int index) {
        // Base case: reached the end of the array; 1 is the multiplicative identity
        if (index == numbers.length) {
            return 1.0;
        }

        // Recursive case: multiply current element by the product of the remaining elements
        return numbers[index] * multiplyRecursive(numbers, index + 1);
    }

    public static void main(String[] args) {
        final int TOTAL_NUMBERS = 5;

        try (Scanner scanner = new Scanner(System.in)) {
            double[] numbers = collectNumbers(scanner, 0, TOTAL_NUMBERS);
            double product = multiplyRecursive(numbers, 0);
            System.out.println("Product of the " + TOTAL_NUMBERS + " numbers: " + product);
        }
    }
}