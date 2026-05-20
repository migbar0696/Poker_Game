package gui;

import javax.swing.*;
import java.awt.*;

/**
 * Control panel with betting buttons
 */
public class ControlPanel extends JPanel {
    private JButton foldButton;
    private JButton checkButton;
    private JButton callButton;
    private JButton raiseButton;
    private JButton allInButton;
    
    public ControlPanel() {
        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        setBackground(new Color(80, 80, 80));
        setPreferredSize(new Dimension(1000, 60));
        
        // Create buttons
        foldButton = createButton("FOLD");
        checkButton = createButton("CHECK");
        callButton = createButton("CALL");
        raiseButton = createButton("RAISE");
        allInButton = createButton("ALL-IN");
        
        // Add buttons
        add(foldButton);
        add(checkButton);
        add(callButton);
        add(raiseButton);
        add(allInButton);
    }
    
    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setPreferredSize(new Dimension(100, 40));
        return button;
    }
    
    public JButton getFoldButton() {
        return foldButton;
    }
    
    public JButton getCheckButton() {
        return checkButton;
    }
    
    public JButton getCallButton() {
        return callButton;
    }
    
    public JButton getRaiseButton() {
        return raiseButton;
    }
    
    public JButton getAllInButton() {
        return allInButton;
    }
}
