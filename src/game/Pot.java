package game;

import model.Player;
import java.util.*;

/**
 * Manages pot and betting rounds
 */
public class Pot {
    private int totalAmount;
    private Map<Player, Integer> playerContributions;
    
    public Pot() {
        this.totalAmount = 0;
        this.playerContributions = new HashMap<>();
    }
    
    /**
     * Add chips to the pot from a player
     */
    public void addChips(Player player, int amount) {
        this.totalAmount += amount;
        playerContributions.put(player, playerContributions.getOrDefault(player, 0) + amount);
    }
    
    /**
     * Get total pot size
     */
    public int getTotal() {
        return this.totalAmount;
    }
    
    /**
     * Reset pot for new round
     */
    public void reset() {
        this.totalAmount = 0;
        this.playerContributions.clear();
    }
    
    /**
     * Get how much a specific player has contributed
     */
    public int getPlayerContribution(Player player) {
        return playerContributions.getOrDefault(player, 0);
    }
    
    @Override
    public String toString() {
        return "Pot: " + totalAmount + " chips";
    }
}
