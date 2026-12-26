import java.util.Scanner;

class PowerWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base number: ");
        int num = sc.nextInt();
        System.out.print("Enter power (non-negative integer): ");
        int power = sc.nextInt();
        long result = 1;
        int counter = 0;
        while (counter < power) {
            result *= num;
            counter++;
        }
        System.out.println(num + "^" + power + " = " + result);
        sc.close();
    }
}
