import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/**
 * GUI Panel for Vertex Cover Problem
 */
public class VertexCoverPanel extends JPanel {
    
    private JTextArea inputArea;
    private JTextArea outputArea;
    private JLabel resultLabel;
    private JButton solveButton;
    private JButton backButton;
    
    public VertexCoverPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(245, 245, 250));
        
        // Header
        JPanel header = new JPanel();
        header.setBackground(new Color(60, 179, 113));
        header.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JLabel title = new JLabel("Vertex Cover Problem");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        header.add(title);
        
        // Main content panel
        JPanel contentPanel = new JPanel(new BorderLayout(10, 10));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        contentPanel.setBackground(new Color(245, 245, 250));
        
        // Input panel
        JPanel inputPanel = createSectionPanel("Input: Graph", 
            new Color(240, 255, 240));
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
        resultLabel = new JLabel("Click 'Solve' to find the approximate vertex cover");
        resultLabel.setFont(new Font("Arial", Font.BOLD, 16));
        resultLabel.setForeground(new Color(50, 50, 50));
        resultLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        outputPanel.add(resultLabel, BorderLayout.NORTH);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(new Color(245, 245, 250));
        
        solveButton = new JButton("Solve Vertex Cover");
        solveButton.setFont(new Font("Arial", Font.BOLD, 16));
        solveButton.setBackground(new Color(60, 179, 113));
        solveButton.setForeground(Color.WHITE);
        solveButton.setPreferredSize(new Dimension(170, 40));
        solveButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        solveButton.addActionListener(e -> solveVertexCover());
        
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
        sb.append("Vertices: A(0), B(1), C(2), D(3), E(4), F(5)\n\n");
        sb.append("Edges:\n");
        sb.append("  A - B\n");
        sb.append("  A - C\n");
        sb.append("  B - D\n");
        sb.append("  C - D\n");
        sb.append("  C - E\n");
        sb.append("  D - E\n");
        sb.append("  D - F\n");
        sb.append("  E - F\n");
        inputArea.setText(sb.toString());
    }
    
    private void solveVertexCover() {
        solveButton.setEnabled(false);
        outputArea.setText("Solving...\n");
        outputArea.setForeground(new Color(30, 30, 30));
        resultLabel.setText("Solving... Please wait");
        resultLabel.setForeground(new Color(100, 100, 100));
        
        SwingUtilities.invokeLater(() -> {
            long startTime = System.nanoTime();
            
            // Sample graph data
            List<VertexCoverApproximation.Edge> edges = new ArrayList<>();
            edges.add(new VertexCoverApproximation.Edge(0, 1));
            edges.add(new VertexCoverApproximation.Edge(0, 2));
            edges.add(new VertexCoverApproximation.Edge(1, 3));
            edges.add(new VertexCoverApproximation.Edge(2, 3));
            edges.add(new VertexCoverApproximation.Edge(2, 4));
            edges.add(new VertexCoverApproximation.Edge(3, 4));
            edges.add(new VertexCoverApproximation.Edge(3, 5));
            edges.add(new VertexCoverApproximation.Edge(4, 5));
            
            int numVertices = 6;
            char[] vertexLabels = {'A', 'B', 'C', 'D', 'E', 'F'};
            
            // Solve using 2-approximation
            Set<Integer> vertexCover = VertexCoverApproximation.approximateVertexCover(
                edges, numVertices);
            
            long endTime = System.nanoTime();
            double executionTime = (endTime - startTime) / 1_000_000.0;
            
            // Display results
            List<Character> coverList = new ArrayList<>();
            for (int vertex : vertexCover) {
                coverList.add(vertexLabels[vertex]);
            }
            Collections.sort(coverList);
            
            int optimalSize = 3;
            double approximationRatio = (double) vertexCover.size() / optimalSize;
            
            StringBuilder result = new StringBuilder();
            result.append("Algorithm: 2-Approximation (Greedy Edge-Picking)\n");
            result.append("----------------------------------------\n\n");
            result.append("Approximate Vertex Cover:\n");
            result.append("{");
            for (int i = 0; i < coverList.size(); i++) {
                result.append(coverList.get(i));
                if (i < coverList.size() - 1) {
                    result.append(", ");
                }
            }
            result.append("}\n\n");
            result.append("Cover Size: ").append(vertexCover.size()).append("\n");
            result.append("Optimal Cover Size: ").append(optimalSize).append("\n");
            result.append(String.format("Approximation Ratio: %.2f\n", approximationRatio));
            result.append(String.format("Execution Time: %.2f ms\n", executionTime));
            
            outputArea.setText(result.toString());
            outputArea.setForeground(new Color(30, 30, 30));
            resultLabel.setText(String.format("Solution found! Cover Size: %d (Ratio: %.2f)", 
                vertexCover.size(), approximationRatio));
            resultLabel.setForeground(new Color(0, 128, 0));
            
            solveButton.setEnabled(true);
        });
    }
}

