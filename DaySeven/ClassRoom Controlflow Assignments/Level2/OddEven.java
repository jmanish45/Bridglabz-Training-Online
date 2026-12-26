import java.util.Scanner;

class OddEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a natural number: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Not a natural number.");
        } else {
            for (int i = 1; i <= n; i++) {
                System.out.println(i + (i % 2 == 0 ? " is even" : " is odd"));
            }
        }
        sc.close();
    }
}
