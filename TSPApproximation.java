import java.util.*;

/**
 * Traveling Salesman Problem (TSP) Approximation
 * 
 * Uses the Nearest Neighbor heuristic to find an approximate solution.
 * The algorithm starts from a vertex and repeatedly visits the nearest unvisited vertex.
 */
public class TSPApproximation {
    
    /**
     * Solves the TSP using Nearest Neighbor heuristic and displays results
     */
    public static void solve() {
        System.out.println("----------------------------------------");
        System.out.println("Problem: Traveling Salesman Problem (TSP)");
        System.out.println("Algorithm: Nearest Neighbor Heuristic");
        System.out.println("----------------------------------------\n");
        
        long startTime = System.nanoTime();
        
        // Sample hardcoded input: Graph with 5 cities (A, B, C, D, E)
        // Adjacency matrix representing distances
        int[][] graph = {
            //    A   B   C   D   E
            {0,  10, 15, 20, 25},  // A
            {10, 0,  35, 25, 20},  // B
            {15, 35, 0,  30, 15},  // C
            {20, 25, 30, 0,  10},  // D
            {25, 20, 15, 10, 0 }   // E
        };
        
        char[] cities = {'A', 'B', 'C', 'D', 'E'};
        int n = cities.length;
        
        // Display input
        System.out.println("Input: Adjacency Matrix (Distance between cities)");
        System.out.println("Cities: A, B, C, D, E");
        System.out.println("\nDistance Matrix:");
        System.out.print("    ");
        for (char city : cities) {
            System.out.print(city + "   ");
        }
        System.out.println();
        
        for (int i = 0; i < n; i++) {
            System.out.print(cities[i] + "   ");
            for (int j = 0; j < n; j++) {
                System.out.printf("%-4d", graph[i][j]);
            }
            System.out.println();
        }
        System.out.println();
        
        // Solve using Nearest Neighbor
        List<Integer> path = nearestNeighborTSP(graph, n);
        
        // Calculate total cost
        int totalCost = 0;
        for (int i = 0; i < path.size() - 1; i++) {
            totalCost += graph[path.get(i)][path.get(i + 1)];
        }
        
        long endTime = System.nanoTime();
        double executionTime = (endTime - startTime) / 1_000_000.0;
        
        // Display approximate path
        System.out.println("Approximate Path:");
        StringBuilder pathStr = new StringBuilder();
        for (int i = 0; i < path.size(); i++) {
            pathStr.append(cities[path.get(i)]);
            if (i < path.size() - 1) {
                pathStr.append(" → ");
            }
        }
        System.out.println(pathStr.toString());
        
        // Display results
        System.out.println("Total Cost: " + totalCost);
        
        // For this small instance, optimal cost is 75 (A→C→E→D→B→A)
        // Verified by checking multiple tour possibilities
        int optimalCost = 75;
        double approximationRatio = (double) totalCost / optimalCost;
        System.out.println("Optimal Cost: " + optimalCost);
        System.out.printf("Approximation Ratio: %.2f%n", approximationRatio);
        System.out.printf("Execution Time: %.2f ms%n", executionTime);
        System.out.println("----------------------------------------");
    }
    
    /**
     * Nearest Neighbor heuristic for TSP
     * 
     * @param graph Adjacency matrix representing distances
     * @param n Number of vertices
     * @return List of vertex indices representing the approximate path
     */
    public static List<Integer> nearestNeighborTSP(int[][] graph, int n) {
        List<Integer> path = new ArrayList<>();
        boolean[] visited = new boolean[n];
        
        // Start from vertex 0 (city A)
        int current = 0;
        path.add(current);
        visited[current] = true;
        
        // Visit n-1 remaining vertices
        for (int i = 0; i < n - 1; i++) {
            int nearest = -1;
            int minDistance = Integer.MAX_VALUE;
            
            // Find the nearest unvisited vertex
            for (int j = 0; j < n; j++) {
                if (!visited[j] && graph[current][j] < minDistance && graph[current][j] > 0) {
                    minDistance = graph[current][j];
                    nearest = j;
                }
            }
            
            // Move to the nearest vertex
            if (nearest != -1) {
                path.add(nearest);
                visited[nearest] = true;
                current = nearest;
            }
        }
        
        // Return to the starting vertex
        path.add(0);
        
        return path;
    }
}

