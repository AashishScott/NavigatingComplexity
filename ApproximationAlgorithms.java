import java.util.Scanner;

/**
 * Main class for Navigating Complexity - Approximation Algorithms for NP-Hard Problems
 * 
 * This project demonstrates approximation algorithms for:
 * 1. Traveling Salesman Problem (TSP)
 * 2. Vertex Cover Problem
 * 3. Set Cover Problem
 */
public class ApproximationAlgorithms {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("========================================");
        System.out.println("  Navigating Complexity");
        System.out.println("  Approximation Algorithms for NP-Hard Problems");
        System.out.println("========================================\n");
        
        while (true) {
            System.out.println("Select an algorithm to run:");
            System.out.println("1. Traveling Salesman Problem (TSP)");
            System.out.println("2. Vertex Cover Problem");
            System.out.println("3. Set Cover Problem");
            System.out.println("4. Run All Algorithms");
            System.out.println("5. Launch GUI Application");
            System.out.println("6. Exit");
            System.out.print("\nEnter your choice (1-6): ");
            
            int choice;
            try {
                if (scanner.hasNextInt()) {
                    choice = scanner.nextInt();
                } else {
                    System.out.println("Invalid input. Please enter a number between 1 and 6.\n");
                    scanner.next(); // Clear the invalid input
                    continue;
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number between 1 and 6.\n");
                if (scanner.hasNextLine()) {
                    scanner.nextLine(); // Clear the buffer
                }
                continue;
            }
            
            System.out.println();
            
            switch (choice) {
                case 1:
                    TSPApproximation.solve();
                    break;
                case 2:
                    VertexCoverApproximation.solve();
                    break;
                case 3:
                    SetCoverApproximation.solve();
                    break;
                case 4:
                    TSPApproximation.solve();
                    System.out.println("\n" + "=".repeat(50) + "\n");
                    VertexCoverApproximation.solve();
                    System.out.println("\n" + "=".repeat(50) + "\n");
                    SetCoverApproximation.solve();
                    break;
                case 5:
                    System.out.println("Launching GUI Application...");
                    scanner.close();
                    // Launch GUI in a separate thread
                    javax.swing.SwingUtilities.invokeLater(() -> {
                        try {
                            new ApproximationAlgorithmsGUI().setVisible(true);
                        } catch (Exception e) {
                            System.err.println("Error launching GUI: " + e.getMessage());
                            e.printStackTrace();
                        }
                    });
                    return;
                case 6:
                    System.out.println("Thank you for using Navigating Complexity!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please select a number between 1 and 6.\n");
            }
            
            System.out.println("\n" + "=".repeat(50) + "\n");
        }
    }
}

