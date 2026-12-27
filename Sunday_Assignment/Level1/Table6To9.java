import java.util.Scanner;

// Class to compute and display multiplication table from 6 to 9
class TableSixToNine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read number and validate
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        if (num <= 0) {
            System.err.println("Invalid input. Please enter a positive integer.");
            System.exit(0);
        }

        int start = 6;
        int end = 9;
        int[] mulRes = new int[end - start + 1];

        // Store results from 6 to 9
        for (int i = 0; i < mulRes.length; i++) {
            mulRes[i] = num * (start + i);
        }

        // Display results
        for (int i = 0; i < mulRes.length; i++) {
            System.out.println(num + " * " + (start + i) + " = " + mulRes[i]);
        }

        sc.close();
    }
}
