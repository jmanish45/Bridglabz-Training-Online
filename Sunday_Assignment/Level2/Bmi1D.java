import java.util.Scanner;

// Computes BMI and weight status using 1D arrays
// Thresholds: <=18.4 Underweight, 18.5-24.9 Normal, 25.0-39.9 Overweight, >=40.0 Obese
class BmiCalculator1D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.err.println("Invalid count. Enter a positive integer.");
            System.exit(0);
        }

        double[] weight = new double[n];
        double[] height = new double[n];
        double[] bmi = new double[n];
        String[] status = new String[n];

        // Read weight (kg) and height (m) with validation
        for (int i = 0; i < weight.length; i++) {
            System.out.println("Person " + (i + 1) + ":");
            System.out.print("Weight (kg): ");
            double w = sc.nextDouble();
            System.out.print("Height (m): ");
            double h = sc.nextDouble();

            if (w <= 0 || h <= 0) {
                System.err.println("Invalid input. Enter positive values.");
                i--;
                continue;
            }
            weight[i] = w;
            height[i] = h;
        }

        // Compute BMI and status
        for (int i = 0; i < bmi.length; i++) {
            bmi[i] = weight[i] / (height[i] * height[i]);
            if (bmi[i] <= 18.4) {
                status[i] = "Underweight";
            } else if (bmi[i] <= 24.9) {
                status[i] = "Normal";
            } else if (bmi[i] <= 39.9) {
                status[i] = "Overweight";
            } else {
                status[i] = "Obese";
            }
        }

        System.out.println("\nBMI Report:");
        for (int i = 0; i < bmi.length; i++) {
            System.out.printf("Person %d | Height: %.2f m | Weight: %.2f kg | BMI: %.2f | Status: %s%n",
                    (i + 1), height[i], weight[i], bmi[i], status[i]);
        }
        sc.close();
    }
}
