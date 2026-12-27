import java.util.Scanner;

// Class to store and display FizzBuzz results in a String array
class FizzBuzzArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read and validate positive integer
        System.out.print("Enter a positive integer: ");
        int num = sc.nextInt();
        if (num <= 0) {
            System.err.println("Invalid input. Please enter a positive integer.");
            System.exit(0);
        }

        String[] res = new String[num + 1];

        // Fill array from 0 to num
        for (int i = 0; i < res.length; i++) {
            if (i == 0) {
                res[i] = String.valueOf(i);
            } else if (i % 3 == 0 && i % 5 == 0) {
                res[i] = "FizzBuzz";
            } else if (i % 3 == 0) {
                res[i] = "Fizz";
            } else if (i % 5 == 0) {
                res[i] = "Buzz";
            } else {
                res[i] = String.valueOf(i);
            }
        }

        // Display array results
        for (int i = 0; i < res.length; i++) {
            System.out.println("Position " + i + " = " + res[i]);
        }

        sc.close();
    }
}
