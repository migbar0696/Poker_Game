package gui;

import model.Card;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Displays the poker table with community cards and pot
 */
public class TablePanel extends JPanel {
    private String potText;
    private String stageText;
    private List<Card> communityCards;
    
    public TablePanel() {
        setBackground(new Color(0, 100, 0)); // Green table
        potText = "Pot: $0";
        stageText = "Pre-Flop";
        communityCards = new ArrayList<>();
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
        
        // Draw community cards
        g2d.drawString("Community Cards:", 50, 200);
        if (communityCards.isEmpty()) {
            drawCardPlaceholders(g2d, 50, 230, 5);
        } else {
            drawCommunityCards(g2d, 50, 230);
        }
    }
    
    private void drawCommunityCards(Graphics2D g, int x, int y) {
        for (int i = 0; i < communityCards.size(); i++) {
            Card card = communityCards.get(i);
            int cardX = x + (i * 80);
            drawCard(g, card, cardX, y);
        }
    }
    
    private void drawCard(Graphics2D g, Card card, int x, int y) {
        g.setColor(Color.WHITE);
        g.fillRect(x, y, 70, 100);
        g.setColor(Color.BLACK);
        g.setStroke(new BasicStroke(2));
        g.drawRect(x, y, 70, 100);
        
        // Draw card rank and suit
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString(card.getRank().toString(), x + 10, y + 25);
        g.drawString(card.getSuit().toString(), x + 40, y + 85);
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
    
    public void setCommunityCards(List<Card> cards) {
        this.communityCards = new ArrayList<>(cards);
        repaint();
    }
}
