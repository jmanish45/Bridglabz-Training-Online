package DayFour;




import java.util.Scanner;

public class prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int first = sc.nextInt();

        System.out.print("Enter last number: ");
        int last = sc.nextInt();
        int count = 0;
        System.out.print("Primes (" + first + "-" + last + "): [");
        for(int i = first; i <= last; i++) {
            if(i < 2) {
                continue;
            }
            boolean isPrime = true;
            for(int j = 2; j * j <= i; j++) {
                if(i % j == 0) {
                    isPrime = false;
                    break;
                }
            }
            if(isPrime) {
                if(count > 0) {
                    System.out.print(", ");
                }

                System.out.print(i);
                count++;
            }
        }

        System.out.println("] | Count: " + count);

        sc.close();
    }
}
