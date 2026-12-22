package DayFour;

import java.util.Scanner;

public class armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int temp = num;
        int digits = 0;
        long sum = 0;

        while(temp > 0) {
            digits++;
            temp = temp / 10;
        }

        temp = num;

        while(temp > 0) {
            int digit = temp % 10;
            sum += (long) Math.pow(digit, digits);
            temp = temp / 10;
        }

        if(sum == num) {
            System.out.println("Armstrong Number");
        }
        else {
            System.out.println("Not an Armstrong Number");
        }

        sc.close();
    }
}