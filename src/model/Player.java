package model;

import java.util.ArrayList;

/**
 * Represents a player in the poker game.
 * Manages: name, chips, hole cards, betting status, and chip winnings.
 */
public class Player {
    private String name;
    private int chips;
    private ArrayList<Card> hand;
    private boolean folded;
    private int currentBet;
    
    /**
     * Constructor: Creates a player with initial chips
     * @param name Player's name
     * @param initialChips Starting chip amount
     */
    public Player(String name, int initialChips) {
        this.name = name;
        this.chips = initialChips;
        this.hand = new ArrayList<>();
        this.folded = false;
        this.currentBet = 0;
    }
    
    // ========== CARD MANAGEMENT ==========
    
    /**
     * Adds a card to the player's hand
     */
    public void addCard(Card card) {
        this.hand.add(card);
    }
    
    /**
     * Returns the player's current hand
     */
    public ArrayList<Card> getHand() {
        return this.hand;
    }
    
    /**
     * Clears the player's hand (for new round)
     */
    public void clearHand() {
        this.hand.clear();
    }
    
    // ========== BETTING ACTIONS ==========
    
    /**
     * Player folds this round
     */
    public void fold() {
        this.folded = true;
    }
    
    /**
     * Player places a bet and loses chips
     * @param amount Amount to bet
     */
    public void bet(int amount) {
        if (amount > this.chips) {
            amount = this.chips; // All-in if bet exceeds chips
        }
        this.chips -= amount;
        this.currentBet += amount;
    }
    
    /**
     * Player wins the pot
     */
    public void winPot(int amount) {
        this.chips += amount;
    }
    
    // ========== STATE MANAGEMENT ==========
    
    /**
     * Resets player for new round (clears hand, folded status, and bet)
     */
    public void resetForNewRound() {
        this.hand.clear();
        this.folded = false;
        this.currentBet = 0;
    }
    
    // ========== GETTERS ==========
    
    public String getName() {
        return this.name;
    }
    
    public int getChips() {
        return this.chips;
    }
    
    public boolean hasFolded() {
        return this.folded;
    }
    
    public int getCurrentBet() {
        return this.currentBet;
    }
    
    public int getHandSize() {
        return this.hand.size();
    }
    
    /**
     * Check if player is still in the game (has chips and hasn't folded)
     */
    public boolean isActive() {
        return this.chips > 0 && !this.folded;
    }
    
    /**
     * Check if player can bet (has chips left)
     */
    public boolean canBet() {
        return this.chips > 0;
    }
    
    @Override
    public String toString() {
        return name + " - Chips: " + chips + ", Hand: " + hand.size() + 
               ", Folded: " + folded + ", Current Bet: " + currentBet;
    }
}
