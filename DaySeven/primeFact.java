package DaySeven;


import java.util.Scanner;





public class primeFact {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int[] factors = new int[100];
        int count = 0;

        for (int i = 2; i <= n; i++) {

            while (n % i == 0) {
                factors[count] = i;
                count++;
                n = n / i;
            }
        }

        if (n > 1) {
            factors[count] = n;
            count++;
        }

        System.out.print("Prime Factors: [");

        for (int i = 0; i < count; i++) {
            System.out.print(factors[i]);

            if (i < count - 1) {
                System.out.print(", ");
            }
        }

        System.out.println("]");

        sc.close();
    }
}

