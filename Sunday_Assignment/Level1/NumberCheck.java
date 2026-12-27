import java.util.Scanner;

// Class to classify 5 numbers and compare first and last elements
class NumberCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int size = 5;
        int[] nums = new int[size];

        // Read 5 integers from user
        System.out.println("Enter " + nums.length + " numbers:");
        for (int i = 0; i < nums.length; i++) {
            nums[i] = sc.nextInt();
        }

        // Classify each number
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0) {
                if (nums[i] % 2 == 0) {
                    System.out.println(nums[i] + " is positive and even.");
                } else {
                    System.out.println(nums[i] + " is positive and odd.");
                }
            } else if (nums[i] < 0) {
                System.out.println(nums[i] + " is negative.");
            } else {
                System.out.println(nums[i] + " is zero.");
            }
        }

        // Compare first and last elements
        int first = nums[0];
        int last = nums[nums.length - 1];
        if (first == last) {
            System.out.println("First and last elements are equal.");
        } else if (first > last) {
            System.out.println("First element (" + first + ") is greater than last element (" + last + ").");
        } else {
            System.out.println("First element (" + first + ") is less than last element (" + last + ").");
        }

        sc.close();
    }
}
