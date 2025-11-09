import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.List;

/**
 * GUI Panel for Traveling Salesman Problem
 */
public class TSPPanel extends JPanel {
    
    private JTextArea inputArea;
    private JTextArea outputArea;
    private JLabel resultLabel;
    private JButton solveButton;
    private JButton backButton;
    
    public TSPPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(245, 245, 250));
        
        // Header
        JPanel header = new JPanel();
        header.setBackground(new Color(65, 105, 225));
        header.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JLabel title = new JLabel("Traveling Salesman Problem (TSP)");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        header.add(title);
        
        // Main content panel
        JPanel contentPanel = new JPanel(new BorderLayout(10, 10));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        contentPanel.setBackground(new Color(245, 245, 250));
        
        // Input panel
        JPanel inputPanel = createSectionPanel("Input: Distance Matrix", 
            new Color(240, 248, 255));
        inputArea = new JTextArea(12, 30);
        inputArea.setEditable(false);
        inputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        inputArea.setBackground(Color.WHITE);
        inputArea.setForeground(new Color(30, 30, 30));
        JScrollPane inputScroll = new JScrollPane(inputArea);
        inputScroll.setBorder(BorderFactory.createLoweredBevelBorder());
        inputPanel.add(inputScroll, BorderLayout.CENTER);
        
        // Output panel
        JPanel outputPanel = createSectionPanel("Results", 
            new Color(255, 250, 240));
        outputArea = new JTextArea(12, 30);
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        outputArea.setBackground(Color.WHITE);
        outputArea.setForeground(new Color(30, 30, 30));
        JScrollPane outputScroll = new JScrollPane(outputArea);
        outputScroll.setBorder(BorderFactory.createLoweredBevelBorder());
        outputPanel.add(outputScroll, BorderLayout.CENTER);
        
        // Result summary label
        resultLabel = new JLabel("Click 'Solve' to find the approximate solution");
        resultLabel.setFont(new Font("Arial", Font.BOLD, 16));
        resultLabel.setForeground(new Color(50, 50, 50));
        resultLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        outputPanel.add(resultLabel, BorderLayout.NORTH);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(new Color(245, 245, 250));
        
        solveButton = new JButton("Solve TSP");
        solveButton.setFont(new Font("Arial", Font.BOLD, 16));
        solveButton.setBackground(new Color(65, 105, 225));
        solveButton.setForeground(Color.WHITE);
        solveButton.setPreferredSize(new Dimension(140, 40));
        solveButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        solveButton.addActionListener(e -> solveTSP());
        
        backButton = new JButton("Back to Menu");
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.setBackground(new Color(169, 169, 169));
        backButton.setForeground(Color.WHITE);
        backButton.setPreferredSize(new Dimension(140, 40));
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.addActionListener(e -> {
            JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this);
            if (frame instanceof ApproximationAlgorithmsGUI) {
                ((ApproximationAlgorithmsGUI) frame).showMenu();
            }
        });
        
        buttonPanel.add(solveButton);
        buttonPanel.add(backButton);
        
        // Layout
        JPanel leftRightPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        leftRightPanel.add(inputPanel);
        leftRightPanel.add(outputPanel);
        
        contentPanel.add(leftRightPanel, BorderLayout.CENTER);
        contentPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(header, BorderLayout.NORTH);
        add(contentPanel, BorderLayout.CENTER);
        
        // Initialize with sample data
        initializeSampleData();
    }
    
    private JPanel createSectionPanel(String title, Color bgColor) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(bgColor);
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(), 
            title, 
            TitledBorder.LEFT, 
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 16),
            new Color(20, 20, 20)
        ));
        return panel;
    }
    
    private void initializeSampleData() {
        StringBuilder sb = new StringBuilder();
        sb.append("Cities: A, B, C, D, E\n\n");
        sb.append("Distance Matrix:\n");
        sb.append("    A    B    C    D    E\n");
        sb.append("A    0   10   15   20   25\n");
        sb.append("B   10    0   35   25   20\n");
        sb.append("C   15   35    0   30   15\n");
        sb.append("D   20   25   30    0   10\n");
        sb.append("E   25   20   15   10    0\n");
        inputArea.setText(sb.toString());
    }
    
    private void solveTSP() {
        solveButton.setEnabled(false);
        outputArea.setText("Solving...\n");
        outputArea.setForeground(new Color(30, 30, 30));
        resultLabel.setText("Solving... Please wait");
        resultLabel.setForeground(new Color(100, 100, 100));
        
        // Run in background thread to prevent UI freezing
        SwingUtilities.invokeLater(() -> {
            long startTime = System.nanoTime();
            
            // Sample graph data
            int[][] graph = {
                {0,  10, 15, 20, 25},
                {10, 0,  35, 25, 20},
                {15, 35, 0,  30, 15},
                {20, 25, 30, 0,  10},
                {25, 20, 15, 10, 0 }
            };
            
            char[] cities = {'A', 'B', 'C', 'D', 'E'};
            int n = cities.length;
            
            // Solve using Nearest Neighbor
            List<Integer> path = TSPApproximation.nearestNeighborTSP(graph, n);
            
            // Calculate total cost
            int totalCost = 0;
            for (int i = 0; i < path.size() - 1; i++) {
                totalCost += graph[path.get(i)][path.get(i + 1)];
            }
            
            long endTime = System.nanoTime();
            double executionTime = (endTime - startTime) / 1_000_000.0;
            
            // Build path string
            StringBuilder pathStr = new StringBuilder();
            for (int i = 0; i < path.size(); i++) {
                pathStr.append(cities[path.get(i)]);
                if (i < path.size() - 1) {
                    pathStr.append(" → ");
                }
            }
            
            int optimalCost = 75;
            double approximationRatio = (double) totalCost / optimalCost;
            
            // Display results
            StringBuilder result = new StringBuilder();
            result.append("Algorithm: Nearest Neighbor Heuristic\n");
            result.append("----------------------------------------\n\n");
            result.append("Approximate Path:\n");
            result.append(pathStr.toString()).append("\n\n");
            result.append("Total Cost: ").append(totalCost).append("\n");
            result.append("Optimal Cost: ").append(optimalCost).append("\n");
            result.append(String.format("Approximation Ratio: %.2f\n", approximationRatio));
            result.append(String.format("Execution Time: %.2f ms\n", executionTime));
            
            outputArea.setText(result.toString());
            outputArea.setForeground(new Color(30, 30, 30));
            resultLabel.setText(String.format("Solution found! Cost: %d (Ratio: %.2f)", 
                totalCost, approximationRatio));
            resultLabel.setForeground(new Color(0, 128, 0));
            
            solveButton.setEnabled(true);
        });
    }
}

