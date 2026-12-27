import java.util.Scanner;

// Class to store and display multiplication table from 1 to 10
class MultiplicationTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read number and validate
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        if (num <= 0) {
            System.err.println("Invalid input. Please enter a positive integer.");
            System.exit(0);
        }

        int tableSize = 10;
        int[] table = new int[tableSize];

        // Store multiplication results in array
        for (int i = 0; i < table.length; i++) {
            table[i] = num * (i + 1);
        }

        // Display multiplication table from array
        for (int i = 0; i < table.length; i++) {
            System.out.println(num + " * " + (i + 1) + " = " + table[i]);
        }

        sc.close();
    }
}
