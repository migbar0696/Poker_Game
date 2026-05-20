package game;

import model.Card;
import model.Rank;
import model.Suit;
import java.util.*;

/**
 * Evaluates poker hands and ranks them
 */
public class HandEvaluator {
    
    private List<Card> cards;
    private Map<Rank, Integer> rankFrequency;
    private Map<Suit, Integer> suitFrequency;
    private List<Rank> sortedRanks;
    
    /**
     * Evaluates a 5-card poker hand
     * @param hand The 5 cards to evaluate
     * @return The HandRank of this hand
     */
    public HandRank evaluate(List<Card> hand) {
        if (hand.size() != 5) {
            throw new IllegalArgumentException("Hand must have exactly 5 cards");
        }
        
        this.cards = hand;
        this.analyzeHand();
        
        // Check in order from best to worst
        if (isRoyalFlush()) return HandRank.ROYAL_FLUSH;
        if (isStraightFlush()) return HandRank.STRAIGHT_FLUSH;
        if (isFourOfAKind()) return HandRank.FOUR_OF_A_KIND;
        if (isFullHouse()) return HandRank.FULL_HOUSE;
        if (isFlush()) return HandRank.FLUSH;
        if (isStraight()) return HandRank.STRAIGHT;
        if (isThreeOfAKind()) return HandRank.THREE_OF_A_KIND;
        if (isTwoPair()) return HandRank.TWO_PAIR;
        if (isOnePair()) return HandRank.ONE_PAIR;
        
        return HandRank.HIGH_CARD;
    }
    
    /**
     * Count frequency of each rank and suit
     */
    private void analyzeHand() {
        this.rankFrequency = new HashMap<>();
        this.suitFrequency = new HashMap<>();
        
        for (Card card : cards) {
            rankFrequency.put(card.getRank(), rankFrequency.getOrDefault(card.getRank(), 0) + 1);
            suitFrequency.put(card.getSuit(), suitFrequency.getOrDefault(card.getSuit(), 0) + 1);
        }
        
        // Sort ranks for analysis
        this.sortedRanks = new ArrayList<>(rankFrequency.keySet());
        this.sortedRanks.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));
    }
    
    private boolean isRoyalFlush() {
        return isStraightFlush() && sortedRanks.get(0).getValue() == 14;
    }
    
    private boolean isStraightFlush() {
        return isStraight() && isFlush();
    }
    
    private boolean isFourOfAKind() {
        return rankFrequency.containsValue(4);
    }
    
    private boolean isFullHouse() {
        return rankFrequency.containsValue(3) && rankFrequency.containsValue(2);
    }
    
    private boolean isFlush() {
        return suitFrequency.containsValue(5);
    }
    
    private boolean isStraight() {
        if (rankFrequency.size() != 5) return false; // All different ranks
        
        int highest = sortedRanks.get(0).getValue();
        int lowest = sortedRanks.get(4).getValue();
        
        // Normal straight
        if (highest - lowest == 4) return true;
        
        // Ace-low straight (A-2-3-4-5)
        if (highest == 14 && lowest == 2 && sortedRanks.get(3).getValue() == 3) {
            return true;
        }
        
        return false;
    }
    
    private boolean isThreeOfAKind() {
        return rankFrequency.containsValue(3) && !rankFrequency.containsValue(2);
    }
    
    private boolean isTwoPair() {
        int pairCount = 0;
        for (int count : rankFrequency.values()) {
            if (count == 2) pairCount++;
        }
        return pairCount == 2;
    }
    
    private boolean isOnePair() {
        return rankFrequency.containsValue(2) && !rankFrequency.containsValue(3);
    }
    
    /**
     * Compares two hands. Returns positive if hand1 is better, negative if hand2 is better.
     */
    public int compareHands(List<Card> hand1, List<Card> hand2) {
        HandRank rank1 = evaluate(hand1);
        HandRank rank2 = evaluate(hand2);
        
        return Integer.compare(rank1.getValue(), rank2.getValue());
    }
}
