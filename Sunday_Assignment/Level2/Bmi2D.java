import java.util.Scanner;

// Computes BMI and weight status using a 2D array
// Columns: 0 = weight (kg), 1 = height (m), 2 = BMI
class BmiCalculator2D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int number = sc.nextInt();
        if (number <= 0) {
            System.err.println("Invalid count. Enter a positive integer.");
            System.exit(0);
        }

        int wCol = 0, hCol = 1, bCol = 2;
        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];

        // Read weight and height with validation
        for (int i = 0; i < personData.length; i++) {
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
            personData[i][wCol] = w;
            personData[i][hCol] = h;
        }

        // Compute BMI and status
        for (int i = 0; i < personData.length; i++) {
            double w = personData[i][wCol];
            double h = personData[i][hCol];
            personData[i][bCol] = w / (h * h);

            if (personData[i][bCol] <= 18.4) {
                weightStatus[i] = "Underweight";
            } else if (personData[i][bCol] <= 24.9) {
                weightStatus[i] = "Normal";
            } else if (personData[i][bCol] <= 39.9) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        System.out.println("\nBMI Report:");
        for (int i = 0; i < personData.length; i++) {
            System.out.printf("Person %d | Height: %.2f m | Weight: %.2f kg | BMI: %.2f | Status: %s%n",
                    (i + 1), personData[i][hCol], personData[i][wCol], personData[i][bCol], weightStatus[i]);
        }
        sc.close();
    }
}
