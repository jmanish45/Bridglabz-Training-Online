package Question_day3;

import java.util.Scanner;








public class sixth {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter annual income: Rs ");
        double income = scanner.nextDouble();
        scanner.close();

        double baseTax = 0; 
        if(income <= 300000) {
            baseTax = 0;
        }
        else if(income <= 700000) {
            baseTax = (income - 300000) * 0.05;
        }
        else if(income <= 1200000) {
            baseTax = 400000 * 0.05
                    + (income - 700000) * 0.10;
        }
        else {
            baseTax = 400000 * 0.05
                    + 500000 * 0.10
                    + (income - 1200000) * 0.15;
        }
        double cess = baseTax * 0.04;
        double totalTax = baseTax + cess;
        double netIncome = income - totalTax;
        System.out.printf("Base Tax : Rs %.2f%n", baseTax);
        System.out.printf("Cess (4%%) : Rs %.2f%n", cess);
        System.out.printf("Total Tax : Rs %.2f%n", totalTax);
        System.out.printf("Net Income : Rs %.2f%n", netIncome);

    }
}