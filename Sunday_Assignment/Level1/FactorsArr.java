import java.util.Scanner;

// Class to find and store all factors of a number using dynamic array resizing
class FactorsArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read and validate number
        System.out.print("Enter a positive integer: ");
        int num = sc.nextInt();
        if (num <= 0) {
            System.err.println("Invalid input. Please enter a positive integer.");
            System.exit(0);
        }

        int maxFactor = 10;
        int[] factors = new int[maxFactor];
        int idx = 0;

        // Find factors and resize array if full
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                if (idx == maxFactor) {
                    maxFactor = maxFactor * 2;
                    int[] temp = new int[maxFactor];
                    for (int j = 0; j < factors.length; j++) {
                        temp[j] = factors[j];
                    }
                    factors = temp;
                }
                factors[idx] = i;
                idx++;
            }
        }

        // Display factors
        System.out.print("Factors of " + num + ": ");
        for (int i = 0; i < idx; i++) {
            System.out.print(factors[i] + " ");
        }
        System.out.println();

        sc.close();
    }
}
