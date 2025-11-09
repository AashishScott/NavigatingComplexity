import javax.swing.*;
import java.awt.*;

/**
 * GUI Main class for Navigating Complexity - Approximation Algorithms for NP-Hard Problems
 * 
 * This provides a graphical user interface for:
 * 1. Traveling Salesman Problem (TSP)
 * 2. Vertex Cover Problem
 * 3. Set Cover Problem
 */
public class ApproximationAlgorithmsGUI extends JFrame {
    
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private MenuPanel menuPanel;
    private TSPPanel tspPanel;
    private VertexCoverPanel vertexCoverPanel;
    private SetCoverPanel setCoverPanel;
    
    public ApproximationAlgorithmsGUI() {
        setTitle("Navigating Complexity - Approximation Algorithms");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 750);
        setLocationRelativeTo(null);
        
        // Initialize panels
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        menuPanel = new MenuPanel(this);
        tspPanel = new TSPPanel();
        vertexCoverPanel = new VertexCoverPanel();
        setCoverPanel = new SetCoverPanel();
        
        // Add panels to card layout
        mainPanel.add(menuPanel, "MENU");
        mainPanel.add(tspPanel, "TSP");
        mainPanel.add(vertexCoverPanel, "VERTEX_COVER");
        mainPanel.add(setCoverPanel, "SET_COVER");
        
        add(mainPanel);
        cardLayout.show(mainPanel, "MENU");
    }
    
    public void showPanel(String panelName) {
        cardLayout.show(mainPanel, panelName);
    }
    
    public void showMenu() {
        cardLayout.show(mainPanel, "MENU");
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            new ApproximationAlgorithmsGUI().setVisible(true);
        });
    }
}

/**
 * Menu Panel with algorithm selection buttons
 */
class MenuPanel extends JPanel {
    
    public MenuPanel(ApproximationAlgorithmsGUI parent) {
        setLayout(new BorderLayout());
        setBackground(new Color(245, 245, 250));
        
        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(70, 130, 180));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));
        
        JLabel title = new JLabel("Navigating Complexity", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        
        JLabel subtitle = new JLabel("Approximation Algorithms for NP-Hard Problems", JLabel.CENTER);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 18));
        subtitle.setForeground(new Color(255, 255, 255));
        
        titlePanel.setLayout(new BorderLayout());
        titlePanel.add(title, BorderLayout.CENTER);
        titlePanel.add(subtitle, BorderLayout.SOUTH);
        
        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridBagLayout());
        buttonPanel.setBackground(new Color(245, 245, 250));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 20, 10, 20);
        gbc.ipady = 15;
        gbc.ipadx = 20;
        
        // Style for buttons
        Font buttonFont = new Font("Arial", Font.BOLD, 16);
        Dimension buttonSize = new Dimension(350, 55);
        
        // TSP Button
        JButton tspButton = createStyledButton("Traveling Salesman Problem (TSP)", 
            new Color(65, 105, 225), buttonFont, buttonSize);
        tspButton.addActionListener(e -> parent.showPanel("TSP"));
        buttonPanel.add(tspButton, gbc);
        
        // Vertex Cover Button
        JButton vertexCoverButton = createStyledButton("Vertex Cover Problem", 
            new Color(60, 179, 113), buttonFont, buttonSize);
        vertexCoverButton.addActionListener(e -> parent.showPanel("VERTEX_COVER"));
        buttonPanel.add(vertexCoverButton, gbc);
        
        // Set Cover Button
        JButton setCoverButton = createStyledButton("Set Cover Problem", 
            new Color(255, 140, 0), buttonFont, buttonSize);
        setCoverButton.addActionListener(e -> parent.showPanel("SET_COVER"));
        buttonPanel.add(setCoverButton, gbc);
        
        // Exit Button
        JButton exitButton = createStyledButton("Exit", 
            new Color(220, 20, 60), buttonFont, buttonSize);
        exitButton.addActionListener(e -> System.exit(0));
        buttonPanel.add(exitButton, gbc);
        
        add(titlePanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
    }
    
    private JButton createStyledButton(String text, Color color, Font font, Dimension size) {
        JButton button = new JButton(text);
        button.setFont(font);
        button.setPreferredSize(size);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createRaisedBevelBorder());
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(color.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(color);
            }
        });
        
        return button;
    }
}

