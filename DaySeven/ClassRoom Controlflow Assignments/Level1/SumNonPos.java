import java.util.Scanner;

// Sums positive numbers until 0 or negative is entered
class SumUntilNonPositive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double total = 0.0;
        while (true) {
            System.out.print("Enter a number (0 or negative to stop): ");
            double val = sc.nextDouble();
            if (val <= 0) {
                break;
            }
            total += val;
        }
        System.out.println("Total sum: " + total);
        sc.close();
    }
}
