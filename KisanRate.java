import java.util.Scanner;
public class KisanRate{
    static String[] mandis = {
        "Hyderabad",
        "Warangal",
        "Nizamabad",
        "Karimnagar",
        "Khammam"
    };
    static int[] prices = {
        2200, 2500, 2100, 2800, 2400
    };
    static int[] dailyPrices = {
        2200, 2300, 2100, 2500, 2400,
        2600, 2700
    };
    // MODULE 1: BRUTE FORCE
    static void bruteForce() {
        int max = prices[0];
        int min = prices[0];
        String highestMandi = mandis[0];
        String lowestMandi = mandis[0];
        for (int i = 0; i < prices.length; i++) {
            if (prices[i] > max) {
                max = prices[i];
                highestMandi = mandis[i];
            }
            if (prices[i] < min) {
                min = prices[i];
                lowestMandi = mandis[i];
            }
        }
        System.out.println("\n--- Brute Force ---");
        System.out.println("Highest Price: Rs." + max);
        System.out.println("Best Mandi: " + highestMandi);
        System.out.println("Lowest Price: Rs." + min);
        System.out.println("Lowest Price Mandi: " + lowestMandi);
    }
    // MODULE 2: RECURSION ON ARRAYS
    static int recursiveSum(int[] arr, int n) {
        if (n == 0) {
            return 0;
        }
        return arr[n - 1] + recursiveSum(arr, n - 1);
    }
    static void recursion() {
        int total = recursiveSum(prices, prices.length);
        double average = (double) total / prices.length;
        System.out.println("\n--- Recursion ---");
        System.out.println("Total Price: Rs." + total);
        System.out.println("Average Price: Rs." + average);
    }
    // MODULE 3: FIXED SLIDING WINDOW
    static void fixedWindow() {
        int k = 3;
        int sum = 0;
        // Calculate first window sum
        for (int i = 0; i < k; i++) {
            sum += dailyPrices[i];
        }
        int maxSum = sum;
        int start = 0;
        // Slide the window
        for (int i = k; i < dailyPrices.length; i++) {
            sum = sum - dailyPrices[i - k] + dailyPrices[i];
            if (sum > maxSum) {
                maxSum = sum;
                start = i - k + 1;
            }
        }
        double average = (double) maxSum / k;
        System.out.println("\n--- Fixed Sliding Window ---");
        System.out.println("Maximum Average Price: Rs." + average);
        System.out.println("Best Period: Day " + (start + 1)
                + " to Day " + (start + k));
    }
    // MAIN METHOD
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("================================");
        System.out.println("       KISANRATE TRACKER");
        System.out.println("     Mandi Crop-Price Tracker");
        System.out.println("================================");
        System.out.println("\nCrop: Paddy");
        System.out.println("Mandi Prices (per quintal):");
        for (int i = 0; i < mandis.length; i++) {
            System.out.println(mandis[i] + " : Rs." + prices[i]);
        }
        while (true) {
            System.out.println("\n1. Brute Force");
            System.out.println("2. Recursion");
            System.out.println("3. Fixed Sliding Window");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    bruteForce();
                    break;
                case 2:
                    recursion();
                    break;
                case 3:
                    fixedWindow();
                    break;
                case 4:
                    System.out.println("Thank you for using KisanRate!");
                    return;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}