import java.util.Arrays;
import java.util.Scanner;
import java.util.*;

public class Kruskal {
    static int[][] edges;
    static int V, E;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter the number of vertices: ");
        V = input.nextInt();

        System.out.print("Enter the number of edges: ");
        E = input.nextInt();

        edges = new int[E][3];
        System.out.println("Enter each edge as: source destination weight");

        for (int i = 0; i < E; i++) {
            edges[i][0] = input.nextInt();
            edges[i][1] = input.nextInt();
            edges[i][2] = input.nextInt();
        }

        kruskalsMST();
        input.close();
    }

    public static void kruskalsMST() {
        Arrays.sort(edges, Comparator.comparingInt(e -> e[2]));

        DSU dsu = new DSU(V);
        int cost = 0, count = 0;

        System.out.println("Edge: Weight");

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            if (dsu.find(u) != dsu.find(v)) {
                dsu.union(u, v);
                System.out.println(u + "-" + v + ": " + w);
                cost += w;
                count++;
                if (count == V - 1) break;
            }
        }

        System.out.println("Cost of Tree: " + cost);
    }
}

class DSU {
    int[] parent, rank;

    public DSU(int n) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 1;
        }
    }

    public int find(int i) {
        if (parent[i] != i)
            parent[i] = find(parent[i]);
        return parent[i];
    }

    public void union(int x, int y) {
        int s1 = find(x);
        int s2 = find(y);
        if (s1 != s2) {
            if (rank[s1] < rank[s2]) {
                parent[s1] = s2;
            } else if (rank[s1] > rank[s2]) {
                parent[s2] = s1;
            } else {
                parent[s2] = s1;
                rank[s1]++;
            }
        }
    }
}