import java.util.*;

/**
 * Vertex Cover Problem Approximation
 * 
 * Implements a 2-Approximation algorithm using a greedy edge-picking strategy.
 * The algorithm repeatedly picks an edge and adds both endpoints to the cover,
 * then removes all edges incident to those vertices.
 */
public class VertexCoverApproximation {
    
    /**
     * Solves the Vertex Cover problem using 2-approximation algorithm and displays results
     */
    public static void solve() {
        System.out.println("----------------------------------------");
        System.out.println("Problem: Vertex Cover Problem");
        System.out.println("Algorithm: 2-Approximation (Greedy Edge-Picking)");
        System.out.println("----------------------------------------\n");
        
        long startTime = System.nanoTime();
        
        // Sample hardcoded input: Graph with vertices {0,1,2,3,4,5}
        // Represented as list of edges
        List<Edge> edges = new ArrayList<>();
        edges.add(new Edge(0, 1));
        edges.add(new Edge(0, 2));
        edges.add(new Edge(1, 3));
        edges.add(new Edge(2, 3));
        edges.add(new Edge(2, 4));
        edges.add(new Edge(3, 4));
        edges.add(new Edge(3, 5));
        edges.add(new Edge(4, 5));
        
        int numVertices = 6;
        char[] vertexLabels = {'A', 'B', 'C', 'D', 'E', 'F'};
        
        // Display input
        System.out.println("Input: Graph with " + numVertices + " vertices");
        System.out.println("Vertices: A(0), B(1), C(2), D(3), E(4), F(5)");
        System.out.println("\nEdges:");
        for (Edge edge : edges) {
            System.out.println("  " + vertexLabels[edge.u] + " - " + vertexLabels[edge.v]);
        }
        System.out.println();
        
        // Solve using 2-approximation
        Set<Integer> vertexCover = approximateVertexCover(edges, numVertices);
        
        long endTime = System.nanoTime();
        double executionTime = (endTime - startTime) / 1_000_000.0;
        
        // Display approximate solution
        System.out.println("Approximate Vertex Cover:");
        List<Character> coverList = new ArrayList<>();
        for (int vertex : vertexCover) {
            coverList.add(vertexLabels[vertex]);
        }
        Collections.sort(coverList);
        System.out.print("  {");
        for (int i = 0; i < coverList.size(); i++) {
            System.out.print(coverList.get(i));
            if (i < coverList.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("}");
        
        System.out.println("Cover Size: " + vertexCover.size());
        
        // For this small instance, optimal cover is {C, D} or {A, D, E} (size 2 or 3)
        // Minimum vertex cover for this graph is 3 (e.g., {A, D, E})
        int optimalSize = 3;
        double approximationRatio = (double) vertexCover.size() / optimalSize;
        System.out.println("Optimal Cover Size: " + optimalSize);
        System.out.printf("Approximation Ratio: %.2f%n", approximationRatio);
        System.out.printf("Execution Time: %.2f ms%n", executionTime);
        System.out.println("----------------------------------------");
    }
    
    /**
     * 2-Approximation algorithm for Vertex Cover
     * 
     * @param edges List of edges in the graph
     * @param numVertices Number of vertices in the graph
     * @return Set of vertices forming an approximate vertex cover
     */
    public static Set<Integer> approximateVertexCover(List<Edge> edges, int numVertices) {
        Set<Integer> cover = new HashSet<>();
        List<Edge> remainingEdges = new ArrayList<>(edges);
        
        // While there are uncovered edges
        while (!remainingEdges.isEmpty()) {
            // Pick an arbitrary edge (u, v)
            Edge edge = remainingEdges.get(0);
            
            // Add both endpoints to the cover
            cover.add(edge.u);
            cover.add(edge.v);
            
            // Remove all edges incident to u or v
            remainingEdges.removeIf(e -> e.u == edge.u || e.v == edge.u || 
                                         e.u == edge.v || e.v == edge.v);
        }
        
        return cover;
    }
    
    /**
     * Inner class to represent an edge in the graph
     */
    static class Edge {
        int u, v;
        
        Edge(int u, int v) {
            this.u = u;
            this.v = v;
        }
    }
}

