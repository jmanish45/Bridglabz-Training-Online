import java.util.Scanner;

// Calculates student percentages and grades using a 2D marks array
// Columns: 0 = Physics, 1 = Chemistry, 2 = Maths
class StudentGrades2D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.err.println("Invalid count. Enter a positive integer.");
            System.exit(0);
        }

        int pCol = 0, cCol = 1, mCol = 2;
        int subjects = 3;
        double maxTotal = 300.0;

        double[][] marks = new double[n][subjects];
        double[] pct = new double[n];
        String[] grade = new String[n];

        // Read marks into 2D array with validation
        for (int i = 0; i < marks.length; i++) {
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
            marks[i][pCol] = p;
            marks[i][cCol] = c;
            marks[i][mCol] = m;
        }

        // Compute percentage and grade using 2D array
        for (int i = 0; i < marks.length; i++) {
            double total = 0.0;
            for (int j = 0; j < marks[i].length; j++) {
                total += marks[i][j];
            }
            pct[i] = (total / maxTotal) * 100.0;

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
        for (int i = 0; i < marks.length; i++) {
            System.out.printf("Student %d | P: %.1f, C: %.1f, M: %.1f | Percentage: %.2f%% | Grade: %s%n",
                    (i + 1), marks[i][pCol], marks[i][cCol], marks[i][mCol], pct[i], grade[i]);
        }
        sc.close();
    }
}
