
import java.util.Scanner;

public class KisanRate {

    static Scanner sc = new Scanner(System.in);

    // Mandi names
    static String[] mandis = {
        "Hyderabad",
        "Warangal",
        "Nizamabad",
        "Karimnagar",
        "Khammam"
    };

    // Current crop prices per quintal
    static int[] prices = {
        2500, 2700, 2400, 2900, 2600
    };

    // Daily crop prices for each city (7 days)
    static int[][] dailyPrices = {
        {2200, 2250, 2300, 2350, 2400, 2450, 2500},
        {2400, 2450, 2500, 2550, 2600, 2650, 2700},
        {2100, 2150, 2200, 2250, 2300, 2350, 2400},
        {2600, 2650, 2700, 2750, 2800, 2850, 2900},
        {2300, 2350, 2400, 2450, 2500, 2550, 2600}
    };


    // ==========================================
    // MODULE 1: BRUTE FORCE
    // Find the highest and lowest mandi prices
    // ==========================================

    static void findPrices() {

        int max = prices[0];
        int min = prices[0];

        String maxMandi = mandis[0];
        String minMandi = mandis[0];

        for (int i = 1; i < prices.length; i++) {

            if (prices[i] > max) {
                max = prices[i];
                maxMandi = mandis[i];
            }

            if (prices[i] < min) {
                min = prices[i];
                minMandi = mandis[i];
            }
        }

        System.out.println("\nHighest Price: Rs." + max);
        System.out.println("Best Mandi: " + maxMandi);

        System.out.println("Lowest Price: Rs." + min);
        System.out.println("Lowest Price Mandi: " + minMandi);
    }


    // ==========================================
    // MODULE 2: RECURSION ON ARRAYS
    // Calculate total crop price using recursion
    // ==========================================

    static int calculateTotal(int[] arr, int n) {

        if (n == 0) {
            return 0;
        }

        return arr[n - 1] + calculateTotal(arr, n - 1);
    }

    // Calculate average and display above-average mandis

    static void calculateAverage() {

        int total = calculateTotal(prices, prices.length);

        double average = (double) total / prices.length;

        System.out.println("\nAverage Crop Price: Rs." + average);

        System.out.println("\nMandis Offering Above Average Prices:");

        boolean found = false;

        for (int i = 0; i < prices.length; i++) {

            if (prices[i] > average) {

                System.out.println(mandis[i] +
                    " : Rs." + prices[i] +
                    " per quintal - Suitable for selling");

                found = true;
            }
        }

        if (!found) {
            System.out.println("No above-average mandi found.");
        }
    }


    // ==========================================
    // MODULE 3: FIXED SLIDING WINDOW
    // Find the highest average price for 3
    // consecutive days separately for each city
    // ==========================================

    static void analyzeDailyPrices() {

        int k = 3;

        double bestOverallAverage = 0;
        String bestOverallMandi = "";

        System.out.println("\nCity-wise Best 3-Day Price Analysis:");

        for (int i = 0; i < mandis.length; i++) {

            int sum = 0;

            // Calculate the first 3-day window
            for (int j = 0; j < k; j++) {
                sum += dailyPrices[i][j];
            }

            int maxSum = sum;
            int start = 0;

            // Move the 3-day window and find the highest sum
            for (int j = k; j < dailyPrices[i].length; j++) {

                sum = sum - dailyPrices[i][j - k]
                          + dailyPrices[i][j];

                if (sum > maxSum) {
                    maxSum = sum;
                    start = j - k + 1;
                }
            }

            double average = (double) maxSum / k;

            System.out.println("\n" + mandis[i]);
            System.out.println("Highest 3-Day Average: Rs." + average);

            System.out.println("Best Period: Day " +
                (start + 1) + " to Day " + (start + k));

            if (average > bestOverallAverage) {
                bestOverallAverage = average;
                bestOverallMandi = mandis[i];
            }
        }

        System.out.println("\nBest Selling Opportunity:");
        System.out.println("Mandi: " + bestOverallMandi);

        System.out.println("Highest Average Price: Rs."
            + bestOverallAverage + " per quintal");
    }


    // ==========================================
    // MAIN METHOD: CHOICE-BASED MENU
    // Allows the farmer to select an option
    // ==========================================

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n====================================");
            System.out.println("          KISANRATE SYSTEM");
            System.out.println("====================================");

            System.out.println("1. View Mandi Crop Prices");
            System.out.println("2. Find Highest and Lowest Prices");
            System.out.println("3. View Above-Average Mandi Prices");
            System.out.println("4. View City-wise Daily Price Analysis");
            System.out.println("5. Exit");

            System.out.print("\nEnter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nCurrent Paddy Prices:");

                    for (int i = 0; i < mandis.length; i++) {
                        System.out.println(mandis[i] +
                            " : Rs." + prices[i] + " per quintal");
                    }
                    break;

                case 2:
                    System.out.println("\n--- Mandi Price Comparison ---");
                    findPrices();
                    break;

                case 3:
                    System.out.println("\n--- Above-Average Prices ---");
                    calculateAverage();
                    break;

                case 4:
                    System.out.println("\n--- Daily Price Analysis ---");
                    analyzeDailyPrices();
                    break;

                case 5:
                    System.out.println("\nThank you for using KisanRate!");
                    break;

                default:
                    System.out.println("\nInvalid choice! Please enter 1 to 5.");
            }

        } while (choice != 5);

        sc.close();
    }
}
