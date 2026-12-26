package DaySeven;


import java.util.Scanner;

public class firstRepeat {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int visited = 0;
        boolean found = false;

        for (int i = 0; i < n; i++) {

            int mask = 1 << arr[i];

            if ((visited & mask) != 0) {

                System.out.println("First Repeat Found: "
                        + arr[i] + " (at Position " + (i + 1) + ")");

                found = true;
                break;
            }

            visited = visited | mask;
        }

        if (!found) {
            System.out.println("No Repeating Element Found");
        }

        sc.close();
    }
}
