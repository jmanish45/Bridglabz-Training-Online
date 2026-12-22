package Question_day3;

import java.util.Scanner;

public class loan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Credit Score: ");
        int score = sc.nextInt();

        System.out.print("Enter Annual Income: ");
        double income = sc.nextDouble();

        System.out.print("Enter Debt Ratio: ");
        double debt = sc.nextDouble();

        if(score < 600) {
            System.out.println("Loan : Rejected");
        }
        else if(score >= 750 && debt <= 40) {
            System.out.println("Loan : Approved (Prime 9.0%) ");
        }
        else if(score >= 600 && score < 750 && debt <= 35 && income >= 400000) {
            System.out.println("Loan: Approved (Standard 11.5%)");
        }
        else {
            System.out.println("Loan : Manual Review");
        }

        sc.close();
    }
}