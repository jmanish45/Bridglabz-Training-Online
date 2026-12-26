import java.util.Scanner;

class MultiplesBelow100While {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer less than 100: ");
        int num = sc.nextInt();
        if (num <= 0 || num >= 100) {
            System.out.println("Enter a positive integer less than 100.");
        } else {
            int counter = 100;
            System.out.print("Multiples below 100: ");
            while (counter >= 1) {
                if (counter % num == 0) {
                    System.out.print(counter + " ");
                }
                counter--;
            }
            System.out.println();
        }
        sc.close();
    }
}
