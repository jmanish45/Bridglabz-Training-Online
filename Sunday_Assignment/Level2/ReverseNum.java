import java.util.Scanner;

// Reverses a number using arrays
class ReverseNumberArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a non-negative integer: ");
        int num = sc.nextInt();
        if (num < 0) {
            System.err.println("Invalid number. Must be non-negative.");
            System.exit(0);
        }

        // Count digits
        int count = (num == 0) ? 1 : 0;
        int temp = num;
        while (temp > 0) {
            count++;
            temp /= 10;
        }

        // Store digits in original order
        int[] digits = new int[count];
        temp = num;
        for (int i = digits.length - 1; i >= 0; i--) {
            digits[i] = temp % 10;
            temp /= 10;
        }

        // Copy into reverse array
        int[] rev = new int[count];
        for (int i = 0; i < rev.length; i++) {
            rev[i] = digits[digits.length - 1 - i];
        }

        System.out.print("Reversed number: ");
        for (int i = 0; i < rev.length; i++) {
            System.out.print(rev[i]);
        }
        System.out.println();
        sc.close();
    }
}
