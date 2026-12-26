import java.util.Scanner;

class DivisibleByFive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int divisor = 5;
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        boolean isDiv = (num % divisor == 0);
        System.out.println("Is the number " + num + " divisible by 5? " + isDiv);
        sc.close();
    }
}
