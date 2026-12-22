package Question_day3;


import java.util.Scanner;

public class seventh {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter zone (N/S/E/W): ");
        char zone = sc.next().toUpperCase().charAt(0);

        System.out.print("Enter weight in kg: ");
        double weight = sc.nextDouble();

        System.out.print("Hazardous (true/false): ");
        boolean hazardous = sc.nextBoolean();

        System.out.print("Priority (true/false): ");
        boolean priority = sc.nextBoolean();

        double rate = 0;
        double heavyFee = 0;
        double hazardFee = 0;

        switch(zone) {
            case 'N':
                rate = 12;
                break;
            case 'S':
                rate = 15;
                break;
            case 'E':
                rate = 18;
                break;
            case 'W':
                rate = 14;
                break;
            default:
                System.out.println("Invalid zone");
                return;
        }

        double baseCharge = weight * rate;

        if(weight > 50) {
            heavyFee = baseCharge * 0.10;
        }

        if(hazardous) {
            hazardFee = 500;
        }

        double total = baseCharge + heavyFee + hazardFee;

        if(priority) {
            total = total * 1.25;
        }

        System.out.println("Zone Base Charge: Rs " + baseCharge);
        System.out.println("Heavy Fee: Rs " + heavyFee);
        System.out.println("Hazard Escort Fee: Rs " + hazardFee);
        System.out.println("Total Charge: Rs " + total);

        sc.close();
    }
}