import java.util.Scanner;

class PowerFor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base number: ");
        int num = sc.nextInt();
        System.out.print("Enter power (non-negative integer): ");
        int power = sc.nextInt();
        if (num < 0 || power < 0) {
            System.out.println("Enter non-negative integers.");
        } else {
            long result = 1;
            for (int i = 1; i <= power; i++) {
                result *= num;
            }
            System.out.println(num + "^" + power + " = " + result);
        }
        sc.close();
    }
}
