package game;

import model.Card;
import model.Deck;
import model.Player;
import java.util.*;

/**
 * Main game controller - manages the game flow
 */
public class PokerGame {
    private List<Player> players;
    private Deck deck;
    private BettingManager bettingManager;
    private HandEvaluator handEvaluator;
    private List<Card> communityCards;
    private GameStage currentStage;
    
    public enum GameStage {
        PRE_FLOP,
        FLOP,
        TURN,
        RIVER,
        SHOWDOWN
    }
    
    public PokerGame(List<Player> players) {
        this.players = new ArrayList<>(players);
        this.deck = new Deck();
        this.bettingManager = new BettingManager(players, 10);
        this.handEvaluator = new HandEvaluator();
        this.communityCards = new ArrayList<>();
        this.currentStage = GameStage.PRE_FLOP;
    }
    
    /**
     * Start a new game round
     */
    public void startRound() {
        // Reset all players and deck
        for (Player p : players) {
            p.resetForNewRound();
        }
        deck.reset();
        deck.shuffle();
        
        // Clear community cards
        communityCards.clear();
        
        // Reset betting
        bettingManager.reset();
        
        // Deal hole cards (2 to each player)
        for (Player p : players) {
            p.addCard(deck.dealCard());
            p.addCard(deck.dealCard());
        }
        
        currentStage = GameStage.PRE_FLOP;
    }
    
    /**
     * Move to the next stage
     */
    public void nextStage() {
        switch (currentStage) {
            case PRE_FLOP:
                dealFlop();
                currentStage = GameStage.FLOP;
                break;
            case FLOP:
                dealTurn();
                currentStage = GameStage.TURN;
                break;
            case TURN:
                dealRiver();
                currentStage = GameStage.RIVER;
                break;
            case RIVER:
                currentStage = GameStage.SHOWDOWN;
                break;
        }
    }
    
    /**
     * Deal the flop (3 cards)
     */
    private void dealFlop() {
        deck.dealCard(); // Burn card
        for (int i = 0; i < 3; i++) {
            communityCards.add(deck.dealCard());
        }
    }
    
    /**
     * Deal the turn (1 card)
     */
    private void dealTurn() {
        deck.dealCard(); // Burn card
        communityCards.add(deck.dealCard());
    }
    
    /**
     * Deal the river (1 card)
     */
    private void dealRiver() {
        deck.dealCard(); // Burn card
        communityCards.add(deck.dealCard());
    }
    
    /**
     * Get community cards
     */
    public List<Card> getCommunityCards() {
        return new ArrayList<>(communityCards);
    }
    
    /**
     * Get current game stage
     */
    public GameStage getCurrentStage() {
        return currentStage;
    }
    
    /**
     * Get all players
     */
    public List<Player> getPlayers() {
        return new ArrayList<>(players);
    }
    
    /**
     * Get betting manager
     */
    public BettingManager getBettingManager() {
        return bettingManager;
    }
    
    /**
     * Get hand evaluator
     */
    public HandEvaluator getHandEvaluator() {
        return handEvaluator;
    }
}
