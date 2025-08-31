import java.util.*;
import java.util.Arrays;
import java.util.Scanner;

public class TSPGreedy {
    public static void findMinRoute(int[][] tsp) {
        int n = tsp.length;
        boolean[] visited = new boolean[n];
        int[] route = new int[n + 1]; 
        int cost = 0;
        int currentCity = 0;

        visited[currentCity] = true;
        route[0] = currentCity;

        for (int count = 1; count < n; count++) {
            int nextCity = -1;
            int minCost = Integer.MAX_VALUE;

            for (int j = 0; j < n; j++) {
                if (!visited[j] && tsp[currentCity][j] != -1 && tsp[currentCity][j] < minCost) {
                    minCost = tsp[currentCity][j];
                    nextCity = j;
                }
            }

            if (nextCity == -1) {
                System.out.println("No complete tour possible.");
                return;
            }

            cost += minCost;
            visited[nextCity] = true;
            route[count] = nextCity;
            currentCity = nextCity;
        }

        if (tsp[currentCity][0] != -1) {
            cost += tsp[currentCity][0];
            route[n] = 0;
        } 
        else 
        {
            System.out.println("No return path to starting city.");
            return;
        }
        System.out.print("Visited Route: ");
        for (int i = 0; i <= n; i++) {
            System.out.print(route[i]);
            if (i != n) System.out.print(" -> ");
        }
        System.out.println("\nMinimum Cost is: " + cost);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of cities: ");
        int n = scanner.nextInt();

        int[][] tsp = new int[n][n];
        System.out.println("Enter cost matrix (use -1 for no path/self-loop):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                tsp[i][j] = scanner.nextInt();
            }
        }

        findMinRoute(tsp);
        scanner.close();
    }
}