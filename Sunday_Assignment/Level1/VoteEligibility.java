import java.util.Scanner;

// Class to check voting eligibility for 10 students
class VotingEligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Fixed constants as variables
        int studentCount = 10;
        int minVoteAge = 18;
        int[] ages = new int[studentCount];

        // Take age input for each student
        System.out.println("Enter ages of " + ages.length + " students:");
        for (int i = 0; i < ages.length; i++) {
            System.out.print("Student " + (i + 1) + ": ");
            ages[i] = sc.nextInt();
        }

        // Check voting eligibility using array length
        System.out.println("\nResults:");
        for (int i = 0; i < ages.length; i++) {
            if (ages[i] < 0) {
                System.err.println("Invalid age: " + ages[i]);
            } else if (ages[i] >= minVoteAge) {
                System.out.println("The student with the age " + ages[i] + " can vote.");
            } else {
                System.out.println("The student with the age " + ages[i] + " cannot vote.");
            }
        }

        sc.close();
    }
}
