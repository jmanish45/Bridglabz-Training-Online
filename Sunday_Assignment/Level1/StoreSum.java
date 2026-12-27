import java.util.Scanner;

// Class to store up to 10 positive numbers and calculate their sum
class StoreAndSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int maxSize = 10;
        double[] nums = new double[maxSize];
        double total = 0.0;
        int idx = 0;

        // Infinite loop to read user entries
        while (true) {
            if (idx == nums.length) {
                break;
            }
            System.out.print("Enter a positive number (0 or negative to stop): ");
            double val = sc.nextDouble();
            if (val <= 0) {
                break;
            }
            nums[idx] = val;
            idx++;
        }

        // Display numbers and compute total
        System.out.println("\nStored numbers:");
        for (int i = 0; i < idx; i++) {
            System.out.println(nums[i]);
            total += nums[i];
        }

        System.out.println("Total sum: " + total);
        sc.close();
    }
}
