import java.util.*;

/**
 * Set Cover Problem Approximation
 * 
 * Implements a greedy approach that repeatedly picks the set covering
 * the most uncovered elements until all elements are covered.
 */
public class SetCoverApproximation {
    
    /**
     * Solves the Set Cover problem using greedy algorithm and displays results
     */
    public static void solve() {
        System.out.println("----------------------------------------");
        System.out.println("Problem: Set Cover Problem");
        System.out.println("Algorithm: Greedy (Pick set covering most uncovered elements)");
        System.out.println("----------------------------------------\n");
        
        long startTime = System.nanoTime();
        
        // Sample hardcoded input
        // Universe: {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}
        Set<Integer> universe = new HashSet<>();
        for (int i = 1; i <= 10; i++) {
            universe.add(i);
        }
        
        // Collection of sets
        List<Set<Integer>> sets = new ArrayList<>();
        sets.add(new HashSet<>(Arrays.asList(1, 2, 3, 4, 5)));           // S1
        sets.add(new HashSet<>(Arrays.asList(4, 5, 6, 7)));              // S2
        sets.add(new HashSet<>(Arrays.asList(7, 8, 9)));                 // S3
        sets.add(new HashSet<>(Arrays.asList(1, 9, 10)));                // S4
        sets.add(new HashSet<>(Arrays.asList(2, 6, 8, 10)));             // S5
        sets.add(new HashSet<>(Arrays.asList(3, 7, 9)));                 // S6
        
        // Display input
        System.out.println("Input: Set Cover Instance");
        System.out.println("Universe: " + universe);
        System.out.println("\nSets:");
        char setLabel = 'A';
        for (Set<Integer> set : sets) {
            System.out.println("  S" + (setLabel - 'A' + 1) + " (" + setLabel + "): " + set);
            setLabel++;
        }
        System.out.println();
        
        // Solve using greedy algorithm
        List<Integer> selectedSets = greedySetCover(universe, sets);
        
        long endTime = System.nanoTime();
        double executionTime = (endTime - startTime) / 1_000_000.0;
        
        // Display approximate solution
        System.out.println("Approximate Set Cover:");
        System.out.print("  Selected Sets: {");
        for (int i = 0; i < selectedSets.size(); i++) {
            int setIndex = selectedSets.get(i);
            System.out.print("S" + (setIndex + 1) + " (" + (char)('A' + setIndex) + ")");
            if (i < selectedSets.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("}");
        
        // Verify coverage
        Set<Integer> covered = new HashSet<>();
        for (int setIndex : selectedSets) {
            covered.addAll(sets.get(setIndex));
        }
        System.out.println("Covered Elements: " + covered);
        System.out.println("Cover Size: " + selectedSets.size());
        
        // For this instance, optimal cover is {S1, S2, S3, S4} or similar (size 3-4)
        // Minimum set cover for this instance is 3 (e.g., {S1, S2, S3})
        int optimalSize = 3;
        double approximationRatio = (double) selectedSets.size() / optimalSize;
        System.out.println("Optimal Cover Size: " + optimalSize);
        System.out.printf("Approximation Ratio: %.2f%n", approximationRatio);
        System.out.printf("Execution Time: %.2f ms%n", executionTime);
        System.out.println("----------------------------------------");
    }
    
    /**
     * Greedy algorithm for Set Cover
     * 
     * @param universe Set of all elements to be covered
     * @param sets Collection of sets
     * @return List of indices of selected sets forming an approximate cover
     */
    public static List<Integer> greedySetCover(Set<Integer> universe, List<Set<Integer>> sets) {
        List<Integer> cover = new ArrayList<>();
        Set<Integer> uncovered = new HashSet<>(universe);
        
        // While there are uncovered elements
        while (!uncovered.isEmpty()) {
            int bestSetIndex = -1;
            int maxCovered = 0;
            
            // Find the set that covers the most uncovered elements
            for (int i = 0; i < sets.size(); i++) {
                if (cover.contains(i)) {
                    continue; // Skip already selected sets
                }
                
                Set<Integer> set = sets.get(i);
                int coveredCount = 0;
                
                // Count how many uncovered elements this set covers
                for (Integer element : set) {
                    if (uncovered.contains(element)) {
                        coveredCount++;
                    }
                }
                
                // Update best set if this one covers more
                if (coveredCount > maxCovered) {
                    maxCovered = coveredCount;
                    bestSetIndex = i;
                }
            }
            
            // Add the best set to the cover
            if (bestSetIndex != -1) {
                cover.add(bestSetIndex);
                // Remove covered elements from uncovered set
                uncovered.removeAll(sets.get(bestSetIndex));
            } else {
                break; // No set can cover remaining elements
            }
        }
        
        return cover;
    }
}

