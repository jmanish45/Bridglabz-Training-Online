import java.util.Scanner;

// Class to calculate mean height of 11 football players
class MeanHeight {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int teamSize = 11;
        double[] heights = new double[teamSize];
        double sum = 0.0;

        // Read heights with validation
        System.out.println("Enter heights of " + heights.length + " players:");
        for (int i = 0; i < heights.length; i++) {
            System.out.print("Player " + (i + 1) + ": ");
            double h = sc.nextDouble();
            if (h <= 0) {
                System.err.println("Invalid height. Enter a positive value.");
                i--;
                continue;
            }
            heights[i] = h;
            sum += heights[i];
        }

        double mean = sum / heights.length;
        System.out.println("Mean height of the football team: " + mean);

        sc.close();
    }
}
