import java.util.Scanner;

class FactorsWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int num = sc.nextInt();
        if (num <= 0) {
            System.out.println("Please enter a positive integer.");
        } else {
            int counter = 1;
            System.out.print("Factors: ");
            while (counter < num) {
                if (num % counter == 0) {
                    System.out.print(counter + " ");
                }
                counter++;
            }
            System.out.println();
        }
        sc.close();
    }
}
