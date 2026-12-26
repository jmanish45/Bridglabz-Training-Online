import java.util.Scanner;

class CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int num = sc.nextInt();
        int temp = Math.abs(num);
        int count = (temp == 0) ? 1 : 0;
        while (temp != 0) {
            temp /= 10;
            count++;
        }
        System.out.println("Number of digits in " + num + ": " + count);
        sc.close();
    }
}
