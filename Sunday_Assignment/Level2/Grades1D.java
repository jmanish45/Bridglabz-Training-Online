import java.util.Scanner;

// Calculates student percentages and grades using 1D arrays
// Grades: >=80 A, >=70 B, >=60 C, >=50 D, >=40 E, <40 R
class StudentGrades1D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.err.println("Invalid count. Enter a positive integer.");
            System.exit(0);
        }

        double maxTotal = 300.0;
        double[] phy = new double[n];
        double[] chem = new double[n];
        double[] math = new double[n];
        double[] pct = new double[n];
        String[] grade = new String[n];

        // Read marks with validation
        for (int i = 0; i < phy.length; i++) {
            System.out.println("Student " + (i + 1) + ":");
            System.out.print("Physics: ");
            double p = sc.nextDouble();
            System.out.print("Chemistry: ");
            double c = sc.nextDouble();
            System.out.print("Maths: ");
            double m = sc.nextDouble();

            if (p < 0 || c < 0 || m < 0) {
                System.err.println("Marks cannot be negative. Enter again.");
                i--;
                continue;
            }
            phy[i] = p;
            chem[i] = c;
            math[i] = m;
        }

        // Compute percentage and grade
        for (int i = 0; i < pct.length; i++) {
            pct[i] = ((phy[i] + chem[i] + math[i]) / maxTotal) * 100.0;
            if (pct[i] >= 80) {
                grade[i] = "A";
            } else if (pct[i] >= 70) {
                grade[i] = "B";
            } else if (pct[i] >= 60) {
                grade[i] = "C";
            } else if (pct[i] >= 50) {
                grade[i] = "D";
            } else if (pct[i] >= 40) {
                grade[i] = "E";
            } else {
                grade[i] = "R";
            }
        }

        System.out.println("\nStudent Results:");
        for (int i = 0; i < pct.length; i++) {
            System.out.printf("Student %d | P: %.1f, C: %.1f, M: %.1f | Percentage: %.2f%% | Grade: %s%n",
                    (i + 1), phy[i], chem[i], math[i], pct[i], grade[i]);
        }
        sc.close();
    }
}
