import java.util.Scanner;

class MultiplesBelow100For {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer less than 100: ");
        int num = sc.nextInt();
        if (num <= 0 || num >= 100) {
            System.out.println("Enter a positive integer less than 100.");
        } else {
            System.out.print("Multiples below 100: ");
            for (int i = 100; i >= 1; i--) {
                if (i % num != 0) {
                    continue;
                }
                System.out.print(i + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
