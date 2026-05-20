package gui;

import javax.swing.*;
import java.awt.*;

/**
 * Displays the poker table with community cards and pot
 */
public class TablePanel extends JPanel {
    private String potText;
    private String stageText;
    
    public TablePanel() {
        setBackground(new Color(0, 100, 0)); // Green table
        potText = "Pot: $0";
        stageText = "Pre-Flop";
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Draw pot info
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString(potText, 50, 50);
        
        // Draw stage info
        g2d.drawString("Stage: " + stageText, 50, 100);
        
        // Draw community cards placeholder
        g2d.drawString("Community Cards:", 50, 200);
        drawCardPlaceholders(g2d, 50, 230, 5);
    }
    
    private void drawCardPlaceholders(Graphics2D g, int x, int y, int count) {
        for (int i = 0; i < count; i++) {
            int cardX = x + (i * 80);
            g.setColor(Color.WHITE);
            g.drawRect(cardX, y, 70, 100);
            g.setColor(new Color(200, 200, 200));
            g.fillRect(cardX + 1, y + 1, 68, 98);
        }
    }
    
    public void updatePot(int amount) {
        potText = "Pot: $" + amount;
        repaint();
    }
    
    public void updateStage(String stage) {
        stageText = stage;
        repaint();
    }
}
