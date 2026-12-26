package DaySeven;


import java.util.Scanner;

public class equilibrium {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter weights:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int total = 0;

        for (int i = 0; i < n; i++) {
            total = total + arr[i];
        }

        int leftSum = 0;
        int position = -1;

        for (int i = 0; i < n; i++) {
            if (leftSum == total - leftSum - arr[i]) {
                position = i;
                break;
            }

            leftSum = leftSum + arr[i];
        }

        if (position != -1) {
            System.out.println("Balance Point: Slot " + (position + 1)
                    + " (Weight: " + arr[position] + ")");
        } else {
            System.out.println("No Balance Point");
        }

        sc.close();
    }
}

