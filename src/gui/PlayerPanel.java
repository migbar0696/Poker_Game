package gui;

import javax.swing.*;
import java.awt.*;

/**
 * Displays a single player's cards, chips, and status
 */
public class PlayerPanel extends JPanel {
    private String playerName;
    private int chips;
    private boolean folded;
    private int handSize;
    
    public PlayerPanel(String name, int initialChips) {
        this.playerName = name;
        this.chips = initialChips;
        this.folded = false;
        this.handSize = 0;
        
        setBackground(new Color(50, 50, 50));
        setPreferredSize(new Dimension(150, 100));
        setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 12));
        
        // Player name
        g2d.drawString(playerName, 10, 20);
        
        // Chips
        g2d.setFont(new Font("Arial", Font.PLAIN, 11));
        g2d.drawString("Chips: $" + chips, 10, 40);
        
        // Hand size
        g2d.drawString("Cards: " + handSize, 10, 55);
        
        // Folded status
        if (folded) {
            g2d.setColor(Color.RED);
            g2d.setFont(new Font("Arial", Font.BOLD, 12));
            g2d.drawString("FOLDED", 10, 75);
        }
    }
    
    public void updateChips(int amount) {
        this.chips = amount;
        repaint();
    }
    
    public void setFolded(boolean folded) {
        this.folded = folded;
        repaint();
    }
    
    public void setHandSize(int size) {
        this.handSize = size;
        repaint();
    }
}
