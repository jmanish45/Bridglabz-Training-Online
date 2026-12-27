import java.util.Scanner;

// Class to split natural numbers from 1 to n into odd and even arrays
class OddEvenArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read and validate natural number
        System.out.print("Enter a natural number: ");
        int num = sc.nextInt();
        if (num <= 0) {
            System.err.println("Invalid input. Not a natural number.");
            System.exit(0);
        }

        int maxArrSize = num / 2 + 1;
        int[] oddArr = new int[maxArrSize];
        int[] evenArr = new int[maxArrSize];
        int oddIdx = 0;
        int evenIdx = 0;

        // Populate odd and even arrays
        for (int i = 1; i <= num; i++) {
            if (i % 2 == 0) {
                evenArr[evenIdx] = i;
                evenIdx++;
            } else {
                oddArr[oddIdx] = i;
                oddIdx++;
            }
        }

        // Print odd numbers
        System.out.print("Odd numbers: ");
        for (int i = 0; i < oddIdx; i++) {
            System.out.print(oddArr[i] + " ");
        }

        // Print even numbers
        System.out.print("\nEven numbers: ");
        for (int i = 0; i < evenIdx; i++) {
            System.out.print(evenArr[i] + " ");
        }
        System.out.println();

        sc.close();
    }
}
