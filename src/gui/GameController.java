package gui;

import game.PokerGame;
import model.Player;
import javax.swing.*;
import java.awt.FlowLayout;
import java.util.ArrayList;
import java.util.List;

/**
 * Connects GUI to game logic - handles all game interactions
 */
public class GameController {
    private PokerGame game;
    private GameWindow window;
    private List<PlayerPanel> playerPanels;
    private int currentPlayerIndex;
    
    public GameController(PokerGame game, GameWindow window) {
        this.game = game;
        this.window = window;
        this.playerPanels = new ArrayList<>();
        this.currentPlayerIndex = 0;
        
        setupButtonListeners();
        startNewGame();
    }
    
    /**
     * Setup button click listeners
     */
    private void setupButtonListeners() {
        ControlPanel controlPanel = window.getControlPanel();
        
        controlPanel.getFoldButton().addActionListener(e -> handleFold());
        controlPanel.getCheckButton().addActionListener(e -> handleCheck());
        controlPanel.getCallButton().addActionListener(e -> handleCall());
        controlPanel.getRaiseButton().addActionListener(e -> handleRaise());
        controlPanel.getAllInButton().addActionListener(e -> handleAllIn());
        
        // Add player panels to window
        setupPlayerPanels();
    }
    
    /**
     * Create and add player panels to the game window
     */
    private void setupPlayerPanels() {
        JPanel playerContainer = window.getPlayerContainer();
        playerContainer.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        
        for (Player player : game.getPlayers()) {
            PlayerPanel panel = new PlayerPanel(player.getName(), player.getChips());
            playerPanels.add(panel);
            playerContainer.add(panel);
        }
    }
    
    /**
     * Start a new game
     */
    private void startNewGame() {
        game.startRound();
        updateDisplay();
    }
    
    /**
     * Handle fold button click
     */
    private void handleFold() {
        Player player = game.getBettingManager().getCurrentPlayer();
        game.getBettingManager().playerFold(player);
        JOptionPane.showMessageDialog(window, player.getName() + " folded!");
        nextPlayer();
    }
    
    /**
     * Handle check button click
     */
    private void handleCheck() {
        Player player = game.getBettingManager().getCurrentPlayer();
        game.getBettingManager().playerCheck(player);
        JOptionPane.showMessageDialog(window, player.getName() + " checked!");
        nextPlayer();
    }
    
    /**
     * Handle call button click
     */
    private void handleCall() {
        Player player = game.getBettingManager().getCurrentPlayer();
        game.getBettingManager().playerCall(player);
        JOptionPane.showMessageDialog(window, player.getName() + " called!");
        nextPlayer();
    }
    
    /**
     * Handle raise button click
     */
    private void handleRaise() {
        Player player = game.getBettingManager().getCurrentPlayer();
        String input = JOptionPane.showInputDialog(window, "Raise amount:");
        
        try {
            int raiseAmount = Integer.parseInt(input);
            game.getBettingManager().playerRaise(player, raiseAmount);
            JOptionPane.showMessageDialog(window, player.getName() + " raised by " + raiseAmount + "!");
            nextPlayer();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(window, "Invalid amount!");
        }
    }
    
    /**
     * Handle all-in button click
     */
    private void handleAllIn() {
        Player player = game.getBettingManager().getCurrentPlayer();
        int allInAmount = player.getChips();
        game.getBettingManager().playerRaise(player, allInAmount);
        JOptionPane.showMessageDialog(window, player.getName() + " went all-in!");
        nextPlayer();
    }
    
    /**
     * Move to next player
     */
    private void nextPlayer() {
        game.getBettingManager().nextPlayer();
        updateDisplay();
        
        // Check if betting round is complete
        if (game.getBettingManager().getActivePlayers() <= 1) {
            nextStage();
        }
    }
    
    /**
     * Move to next game stage
     */
    private void nextStage() {
        game.nextStage();
        JOptionPane.showMessageDialog(window, "Moving to: " + game.getCurrentStage());
        updateDisplay();
        
        if (game.getCurrentStage() == PokerGame.GameStage.SHOWDOWN) {
            handleShowdown();
        }
    }
    
    /**
     * Handle showdown - determine winner
     */
    private void handleShowdown() {
        List<Player> activePlayers = new ArrayList<>();
        for (Player p : game.getPlayers()) {
            if (!p.hasFolded()) {
                activePlayers.add(p);
            }
        }
        
        if (activePlayers.size() == 1) {
            Player winner = activePlayers.get(0);
            game.getBettingManager().distributeWinnings(winner);
            JOptionPane.showMessageDialog(window, winner.getName() + " wins the pot!");
        }
        
        // Ask to play again
        int result = JOptionPane.showConfirmDialog(window, "Play another round?", "Game Over", JOptionPane.YES_NO_OPTION);
        if (result == JOptionPane.YES_OPTION) {
            startNewGame();
        }
    }
    
    /**
     * Update all GUI displays
     */
    private void updateDisplay() {
        TablePanel tablePanel = window.getTablePanel();
        tablePanel.updatePot(game.getBettingManager().getPot().getTotal());
        tablePanel.updateStage(game.getCurrentStage().toString());
        tablePanel.setCommunityCards(game.getCommunityCards());
        
        // Update player panels
        for (int i = 0; i < game.getPlayers().size(); i++) {
            Player player = game.getPlayers().get(i);
            PlayerPanel panel = playerPanels.get(i);
            panel.updateChips(player.getChips());
            panel.setFolded(player.hasFolded());
            panel.setHandSize(player.getHandSize());
        }
        
        // Update player information (simple version - console)
        Player currentPlayer = game.getBettingManager().getCurrentPlayer();
        System.out.println("\n--- " + currentPlayer.getName() + "'s turn ---");
        System.out.println("Current bet: $" + game.getBettingManager().getCurrentBet());
        System.out.println("Your chips: $" + currentPlayer.getChips());
    }
}
