import java.util.Scanner;

public class StockProfit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] prices = new int[6];

        System.out.println("Enter 6 daily stock prices:");
        for (int i = 0; i < prices.length; i++) {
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

        if (maxProfit > 0) {
            System.out.println("Best Trade Profit: Rs " + maxProfit
                    + " (Buy @ Rs " + buyPrice
                    + ", Sell @ Rs " + sellPrice + ")");
        } else {
            System.out.println("Best Trade Profit: Rs 0 (No profitable trade)");
        }

        sc.close();
    }
}