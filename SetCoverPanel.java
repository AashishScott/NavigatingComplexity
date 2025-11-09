import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * GUI Panel for Set Cover Problem
 */
public class SetCoverPanel extends JPanel {
    
    private JTextArea inputArea;
    private JTextArea outputArea;
    private JLabel resultLabel;
    private JButton solveButton;
    private JButton backButton;
    
    public SetCoverPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(245, 245, 250));
        
        // Header
        JPanel header = new JPanel();
        header.setBackground(new Color(255, 140, 0));
        header.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JLabel title = new JLabel("Set Cover Problem");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        header.add(title);
        
        // Main content panel
        JPanel contentPanel = new JPanel(new BorderLayout(10, 10));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        contentPanel.setBackground(new Color(245, 245, 250));
        
        // Input panel
        JPanel inputPanel = createSectionPanel("Input: Sets", 
            new Color(255, 250, 240));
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
            new Color(240, 248, 255));
        outputArea = new JTextArea(12, 30);
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        outputArea.setBackground(Color.WHITE);
        outputArea.setForeground(new Color(30, 30, 30));
        JScrollPane outputScroll = new JScrollPane(outputArea);
        outputScroll.setBorder(BorderFactory.createLoweredBevelBorder());
        outputPanel.add(outputScroll, BorderLayout.CENTER);
        
        // Result summary label
        resultLabel = new JLabel("Click 'Solve' to find the approximate set cover");
        resultLabel.setFont(new Font("Arial", Font.BOLD, 16));
        resultLabel.setForeground(new Color(50, 50, 50));
        resultLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        outputPanel.add(resultLabel, BorderLayout.NORTH);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(new Color(245, 245, 250));
        
        solveButton = new JButton("Solve Set Cover");
        solveButton.setFont(new Font("Arial", Font.BOLD, 16));
        solveButton.setBackground(new Color(255, 140, 0));
        solveButton.setForeground(Color.WHITE);
        solveButton.setPreferredSize(new Dimension(170, 40));
        solveButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        solveButton.addActionListener(e -> solveSetCover());
        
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
        sb.append("Universe: {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}\n\n");
        sb.append("Sets:\n");
        sb.append("  S1 (A): {1, 2, 3, 4, 5}\n");
        sb.append("  S2 (B): {4, 5, 6, 7}\n");
        sb.append("  S3 (C): {7, 8, 9}\n");
        sb.append("  S4 (D): {1, 9, 10}\n");
        sb.append("  S5 (E): {2, 6, 8, 10}\n");
        sb.append("  S6 (F): {3, 7, 9}\n");
        inputArea.setText(sb.toString());
    }
    
    private void solveSetCover() {
        solveButton.setEnabled(false);
        outputArea.setText("Solving...\n");
        outputArea.setForeground(new Color(30, 30, 30));
        resultLabel.setText("Solving... Please wait");
        resultLabel.setForeground(new Color(100, 100, 100));
        
        SwingUtilities.invokeLater(() -> {
            long startTime = System.nanoTime();
            
            // Sample data
            Set<Integer> universe = new HashSet<>();
            for (int i = 1; i <= 10; i++) {
                universe.add(i);
            }
            
            List<Set<Integer>> sets = new ArrayList<>();
            sets.add(new HashSet<>(Arrays.asList(1, 2, 3, 4, 5)));
            sets.add(new HashSet<>(Arrays.asList(4, 5, 6, 7)));
            sets.add(new HashSet<>(Arrays.asList(7, 8, 9)));
            sets.add(new HashSet<>(Arrays.asList(1, 9, 10)));
            sets.add(new HashSet<>(Arrays.asList(2, 6, 8, 10)));
            sets.add(new HashSet<>(Arrays.asList(3, 7, 9)));
            
            // Solve using greedy algorithm
            List<Integer> selectedSets = SetCoverApproximation.greedySetCover(
                universe, sets);
            
            long endTime = System.nanoTime();
            double executionTime = (endTime - startTime) / 1_000_000.0;
            
            // Verify coverage
            Set<Integer> covered = new HashSet<>();
            for (int setIndex : selectedSets) {
                covered.addAll(sets.get(setIndex));
            }
            
            int optimalSize = 3;
            double approximationRatio = (double) selectedSets.size() / optimalSize;
            
            StringBuilder result = new StringBuilder();
            result.append("Algorithm: Greedy (Pick set covering most uncovered)\n");
            result.append("----------------------------------------\n\n");
            result.append("Approximate Set Cover:\n");
            result.append("Selected Sets: {");
            for (int i = 0; i < selectedSets.size(); i++) {
                int setIndex = selectedSets.get(i);
                result.append("S").append(setIndex + 1).append(" (")
                      .append((char)('A' + setIndex)).append(")");
                if (i < selectedSets.size() - 1) {
                    result.append(", ");
                }
            }
            result.append("}\n\n");
            result.append("Covered Elements: ").append(covered).append("\n");
            result.append("Cover Size: ").append(selectedSets.size()).append("\n");
            result.append("Optimal Cover Size: ").append(optimalSize).append("\n");
            result.append(String.format("Approximation Ratio: %.2f\n", approximationRatio));
            result.append(String.format("Execution Time: %.2f ms\n", executionTime));
            
            outputArea.setText(result.toString());
            outputArea.setForeground(new Color(30, 30, 30));
            resultLabel.setText(String.format("Solution found! Cover Size: %d (Ratio: %.2f)", 
                selectedSets.size(), approximationRatio));
            resultLabel.setForeground(new Color(0, 128, 0));
            
            solveButton.setEnabled(true);
        });
    }
}

