package gui;

import javax.swing.*;
import java.awt.*;

/**
 * Main application window
 */
public class GameWindow extends JFrame {
    private TablePanel tablePanel;
    private ControlPanel controlPanel;
    
    public GameWindow() {
        setTitle("Texas Hold'em Poker");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        
        // Create panels
        tablePanel = new TablePanel();
        controlPanel = new ControlPanel();
        
        // Set layout
        setLayout(new BorderLayout(10, 10));
        add(tablePanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);
        
        // Set size and center
        setSize(1000, 700);
        setLocationRelativeTo(null);
    }
    
    public TablePanel getTablePanel() {
        return tablePanel;
    }
    
    public ControlPanel getControlPanel() {
        return controlPanel;
    }
}
