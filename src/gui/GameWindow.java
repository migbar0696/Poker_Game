package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Main application window
 */
public class GameWindow extends JFrame {
    private TablePanel tablePanel;
    private ControlPanel controlPanel;
    private JPanel playerContainer;
    
    public GameWindow() {
        setTitle("Texas Hold'em Poker");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        
        // Create panels
        tablePanel = new TablePanel();
        controlPanel = new ControlPanel();
        playerContainer = new JPanel();
        playerContainer.setLayout(new BorderLayout());
        playerContainer.setBackground(new Color(200, 200, 200));
        playerContainer.setPreferredSize(new Dimension(1000, 120));
        
        // Set layout
        setLayout(new BorderLayout(10, 10));
        add(tablePanel, BorderLayout.CENTER);
        add(playerContainer, BorderLayout.NORTH);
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
    
    public JPanel getPlayerContainer() {
        return playerContainer;
    }
}
