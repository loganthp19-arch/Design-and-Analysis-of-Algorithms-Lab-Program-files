import java.util.*;
import java.util.Arrays;
import java.util.Scanner;

public class TopologicalSortDFS {
    private static void dfs(int node, List<List<Integer>> graph, boolean[] visited, Stack<Integer> stack) {
        visited[node] = true;

        for (int neighbor : graph.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, graph, visited, stack);
            }
        }

        stack.push(node);
    }

    private static List<List<Integer>> buildGraph(int vertices, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
        }

        return graph;
    }

    public static int[] topoSort(int vertices, int[][] edges) {
        List<List<Integer>> graph = buildGraph(vertices, edges);
        boolean[] visited = new boolean[vertices];
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                dfs(i, graph, visited, stack);
            }
        }

        int[] sorted = new int[vertices];
        for (int i = 0; i < vertices; i++) {
            sorted[i] = stack.pop();
        }

        return sorted;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int V = scanner.nextInt();

        System.out.print("Enter number of edges: ");
        int E = scanner.nextInt();

        int[][] edges = new int[E][2];
        System.out.println("Enter edges (source destination):");
        for (int i = 0; i < E; i++) {
            edges[i][0] = scanner.nextInt();
            edges[i][1] = scanner.nextInt();
        }

        int[] result = topoSort(V, edges);

        System.out.println("Topological Sort Order:");
        for (int node : result) {
            System.out.print(node + " ");
        }

        scanner.close();
    }
}