package DayFive;

import java.util.Scanner;

public class hotel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter room type (S/D/U): ");
        char room = sc.next().toUpperCase().charAt(0);

        System.out.print("Enter number of nights: ");
        int nights = sc.nextInt();

        System.out.print("Peak season (true/false): ");
        boolean peak = sc.nextBoolean();

        System.out.print("Weekend (true/false): ");
        boolean weekend = sc.nextBoolean();

        System.out.print("Breakfast (true/false): ");
        boolean breakfast = sc.nextBoolean();

        double rate = 0;

        switch(room) {
            case 'S':
                rate = 2500;
                break;

            case 'D':
                rate = 4000;
                break;

            case 'U':
                rate = 7000;
                break;

            default:
                System.out.println("Invalid room type");
                return;
        }
        if(peak) {
            rate += rate * 0.25;
        }
        if(weekend) {
            rate += 500;
        }
        if(breakfast) {
            rate += 350;
        }
        double total = rate * nights;

        System.out.printf("Nightly Rate: Rs %.2f%n", rate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, total);

        sc.close();
    }
}