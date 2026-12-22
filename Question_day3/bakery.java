package Question_day3;

import java.util.Scanner;

public class bakery {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of bread loaves: ");
        int loaves = sc.nextInt();

        System.out.print("Enter number of butter buns: ");
        int buns = sc.nextInt();

        double breadPrice = 40;
        double bunPrice = 15;
        double bagFee = 5;

        double breadTotal = loaves * breadPrice;
        double bunTotal = buns * bunPrice;

        double total = breadTotal + bunTotal + bagFee;

        System.out.println("Bread Loaves (" + loaves + " x Rs " + breadPrice + "): Rs " + breadTotal);
        System.out.println("Butter Buns (" + buns + " x Rs " + bunPrice + "): Rs " + bunTotal);

        System.out.printf("Carry Bag Fee: Rs %.2f%n", bagFee);
        System.out.printf("Total Payable: Rs %.2f%n", total);

        sc.close();
    }
}