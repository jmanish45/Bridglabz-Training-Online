import java.util.Scanner;

// Finds youngest and tallest among Amar, Akbar, and Anthony
class YoungestAndTallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[names.length];
        double[] heights = new double[names.length];

        // Read and validate ages and heights
        for (int i = 0; i < names.length; i++) {
            System.out.println("Enter details for " + names[i] + ":");
            System.out.print("Age: ");
            int a = sc.nextInt();
            System.out.print("Height (cm): ");
            double h = sc.nextDouble();

            if (a <= 0 || h <= 0) {
                System.err.println("Invalid input. Enter positive values.");
                i--;
                continue;
            }
            ages[i] = a;
            heights[i] = h;
        }

        // Find indices of youngest and tallest
        int youngestIdx = 0;
        int tallestIdx = 0;
        for (int i = 1; i < names.length; i++) {
            if (ages[i] < ages[youngestIdx]) {
                youngestIdx = i;
            }
            if (heights[i] > heights[tallestIdx]) {
                tallestIdx = i;
            }
        }

        System.out.println("\nYoungest: " + names[youngestIdx] + " (Age " + ages[youngestIdx] + ")");
        System.out.println("Tallest: " + names[tallestIdx] + " (Height " + heights[tallestIdx] + " cm)");
        sc.close();
    }
}
