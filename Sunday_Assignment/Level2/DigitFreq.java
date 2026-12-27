import java.util.Scanner;

// Counts and displays the frequency of each digit in a number
class DigitFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a non-negative integer: ");
        long num = sc.nextLong();
        if (num < 0) {
            System.err.println("Invalid number. Must be non-negative.");
            System.exit(0);
        }

        // Count digits
        int count = (num == 0) ? 1 : 0;
        long temp = num;
        while (temp > 0) {
            count++;
            temp /= 10;
        }

        // Store digits in array
        int[] digits = new int[count];
        temp = num;
        for (int i = 0; i < digits.length; i++) {
            digits[i] = (int) (temp % 10);
            temp /= 10;
        }

        // Count frequency of each digit (0-9)
        int[] freq = new int[10];
        for (int i = 0; i < digits.length; i++) {
            freq[digits[i]]++;
        }

        System.out.println("\nDigit Frequencies:");
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] > 0) {
                System.out.println("Digit " + i + ": " + freq[i]);
            }
        }
        sc.close();
    }
}
