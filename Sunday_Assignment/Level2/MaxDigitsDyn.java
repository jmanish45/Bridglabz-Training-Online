import java.util.Scanner;

// Finds largest and second largest digit with dynamic array resizing
class LargestDigitsDynamic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a non-negative integer: ");
        long num = sc.nextLong();
        if (num < 0) {
            System.err.println("Invalid number. Must be non-negative.");
            System.exit(0);
        }

        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int idx = 0;

        // Extract all digits, growing array by +10 when full
        if (num == 0) {
            digits[idx++] = 0;
        } else {
            while (num != 0) {
                if (idx == maxDigit) {
                    maxDigit += 10;
                    int[] temp = new int[maxDigit];
                    for (int i = 0; i < digits.length; i++) {
                        temp[i] = digits[i];
                    }
                    digits = temp;
                }
                digits[idx++] = (int) (num % 10);
                num /= 10;
            }
        }

        // Find largest and second largest distinct digits
        int largest = 0;
        int second = 0;
        for (int i = 0; i < idx; i++) {
            if (digits[i] > largest) {
                second = largest;
                largest = digits[i];
            } else if (digits[i] > second && digits[i] != largest) {
                second = digits[i];
            }
        }

        System.out.println("Largest digit: " + largest);
        System.out.println("Second largest digit: " + second);
        sc.close();
    }
}
