import java.util.*;
import java.util.Arrays;
import java.util.Scanner;

public class FractionalKnapsack {
    static class Item {
        int profit, weight;
        double ratio;

        public Item(int profit, int weight) {
            this.profit = profit;
            this.weight = weight;
            this.ratio = (double) profit / weight;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of items: ");
        int n = input.nextInt();

        System.out.print("Enter the capacity of the knapsack: ");
        int capacity = input.nextInt();

        Item[] items = new Item[n];

        System.out.println("Enter profit and weight for each item:");
        for (int i = 0; i < n; i++) {
            int profit = input.nextInt();
            int weight = input.nextInt();
            items[i] = new Item(profit, weight);
        }

        double maxProfit = getMaxProfit(items, capacity);
        System.out.printf("Maximum profit: %.2f\n", maxProfit);

        input.close();
    }

    public static double getMaxProfit(Item[] items, int capacity) {
        Arrays.sort(items, (a, b) -> Double.compare(b.ratio, a.ratio));

        double totalProfit = 0;

        System.out.println("Item selection (profit:weight -> taken):");
        for (Item item : items) {
            if (capacity == 0)
                break;

            if (item.weight <= capacity) {
                totalProfit += item.profit;
                capacity -= item.weight;
                System.out.printf("%d:%d -> full\n", item.profit, item.weight);
            } 
            else
            {
                double fraction = (double) capacity / item.weight;
                totalProfit += item.profit * fraction;
                System.out.printf("%d:%d -> %.2f%%\n", item.profit, item.weight, fraction * 100);
                capacity = 0;
            }
        }

        return totalProfit;
    }
}