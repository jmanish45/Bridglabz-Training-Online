package DaySeven;

import java.util.Scanner;

public class buySell {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter no. of days: ");
        int n = sc.nextInt();

        int[] prices = new int[n];

        System.out.println("Enter prices:");

        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }

        int minPrice = prices[0];
        int maxProfit = 0;

        int buyPrice = 0;
        int sellPrice = 0;

        for (int i = 1; i < prices.length; i++) {
            int profit = prices[i] - minPrice;
            if (profit > maxProfit) {
                maxProfit = profit;
                buyPrice = minPrice;
                sellPrice = prices[i];
            }

            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }
        }

        System.out.println("Best Profit: Rs " + maxProfit);

        if (maxProfit > 0) {
            System.out.println("BuyPrice " + buyPrice +
                               ", SellPrice" + sellPrice);
        } else {
            System.out.println("No profit possible.");
        }
    }
}

//[70, 15, 50, 30, 65, 40]