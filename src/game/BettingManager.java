package game;

import model.Player;
import java.util.*;

/**
 * Manages betting rounds, current bet, and player turns
 */
public class BettingManager {
    private Pot pot;
    private int currentBet;
    private int smallBlind;
    private int bigBlind;
    private List<Player> players;
    private int currentPlayerIndex;
    
    public BettingManager(List<Player> players, int smallBlind) {
        this.pot = new Pot();
        this.players = players;
        this.smallBlind = smallBlind;
        this.bigBlind = smallBlind * 2;
        this.currentBet = 0;
        this.currentPlayerIndex = 0;
    }
    
    /**
     * Post blinds at the start of a round
     */
    public void postBlinds(Player smallBlindPlayer, Player bigBlindPlayer) {
        smallBlindPlayer.bet(smallBlind);
        pot.addChips(smallBlindPlayer, smallBlind);
        this.currentBet = bigBlind;
        
        bigBlindPlayer.bet(bigBlind);
        pot.addChips(bigBlindPlayer, bigBlind);
    }
    
    /**
     * Player calls the current bet
     */
    public void playerCall(Player player) {
        int amountNeeded = currentBet - pot.getPlayerContribution(player);
        if (amountNeeded > 0) {
            player.bet(amountNeeded);
            pot.addChips(player, amountNeeded);
        }
    }
    
    /**
     * Player raises the bet
     */
    public void playerRaise(Player player, int raiseAmount) {
        int totalBet = currentBet + raiseAmount;
        int amountNeeded = totalBet - pot.getPlayerContribution(player);
        if (amountNeeded > 0 && player.getChips() >= amountNeeded) {
            player.bet(amountNeeded);
            pot.addChips(player, amountNeeded);
            this.currentBet = totalBet;
        }
    }
    
    /**
     * Player folds
     */
    public void playerFold(Player player) {
        player.fold();
    }
    
    /**
     * Player checks (no bet, advances turn)
     */
    public void playerCheck(Player player) {
        // Check is valid only if currentBet is 0 or player has already matched
        // In this simple implementation, we just advance the turn
    }
    
    /**
     * Move to next player in the round
     */
    public void nextPlayer() {
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    }
    
    /**
     * Get current player
     */
    public Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }
    
    /**
     * Count how many players are still active (not folded)
     */
    public int getActivePlayers() {
        int count = 0;
        for (Player p : players) {
            if (!p.hasFolded() && p.canBet()) {
                count++;
            }
        }
        return count;
    }
    
    /**
     * Get the pot
     */
    public Pot getPot() {
        return this.pot;
    }
    
    /**
     * Get current bet amount
     */
    public int getCurrentBet() {
        return this.currentBet;
    }
    
    /**
     * Reset for new round
     */
    public void reset() {
        pot.reset();
        currentBet = 0;
        currentPlayerIndex = 0;
    }
    
    /**
     * Distribute winnings to a player
     */
    public void distributeWinnings(Player winner) {
        winner.winPot(pot.getTotal());
    }
}
