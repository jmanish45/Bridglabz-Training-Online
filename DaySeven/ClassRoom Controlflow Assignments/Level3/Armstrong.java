import java.util.Scanner;

class ArmstrongCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int orig = num;
        int sum = 0;
        while (orig != 0) {
            int digit = orig % 10;
            sum += digit * digit * digit;
            orig /= 10;
        }
        if (sum == num) {
            System.out.println(num + " is an Armstrong Number");
        } else {
            System.out.println(num + " is not an Armstrong Number");
        }
        sc.close();
    }
}
