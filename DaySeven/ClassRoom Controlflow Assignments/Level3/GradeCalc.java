import java.util.Scanner;

// Uses standard course grading: >=80 A, >=70 B, >=60 C, >=50 D, >=40 E, <40 R
class GradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Physics marks: ");
        double phy = sc.nextDouble();
        System.out.print("Enter Chemistry marks: ");
        double chem = sc.nextDouble();
        System.out.print("Enter Maths marks: ");
        double math = sc.nextDouble();

        double avg = (phy + chem + math) / 3.0;
        String grade;
        String remarks;
        if (avg >= 80) {
            grade = "A";
            remarks = "Level 4, above agency-normalized standards";
        } else if (avg >= 70) {
            grade = "B";
            remarks = "Level 3, at agency-normalized standards";
        } else if (avg >= 60) {
            grade = "C";
            remarks = "Level 2, below, but approaching agency-normalized standards";
        } else if (avg >= 50) {
            grade = "D";
            remarks = "Level 1, well below agency-normalized standards";
        } else if (avg >= 40) {
            grade = "E";
            remarks = "Level 1-, too below agency-normalized standards";
        } else {
            grade = "R";
            remarks = "Remedial standards";
        }

        System.out.printf("Average Mark: %.2f%% | Grade: %s | Remarks: %s%n", avg, grade, remarks);
        sc.close();
    }
}
