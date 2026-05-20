package game;

import model.Card;
import model.Rank;
import model.Suit;
import java.util.*;

/**
 * Evaluates poker hands and ranks them, including kicker comparison
 */
public class HandEvaluator {
    
    private List<Card> cards;
    private Map<Rank, Integer> rankFrequency;
    private Map<Suit, Integer> suitFrequency;
    private List<Rank> sortedRanks;
    
    /**
     * Represents a hand's rank and kickers for comparison
     */
    public static class HandScore {
        public HandRank rank;
        public List<Integer> kickers; // Used for tie-breaking
        
        public HandScore(HandRank rank) {
            this.rank = rank;
            this.kickers = new ArrayList<>();
        }
        
        public int compareTo(HandScore other) {
            // First compare hand ranks
            if (this.rank.getValue() != other.rank.getValue()) {
                return Integer.compare(this.rank.getValue(), other.rank.getValue());
            }
            
            // If same rank, compare kickers
            for (int i = 0; i < Math.min(this.kickers.size(), other.kickers.size()); i++) {
                if (!this.kickers.get(i).equals(other.kickers.get(i))) {
                    return Integer.compare(this.kickers.get(i), other.kickers.get(i));
                }
            }
            
            return 0; // Hands are equal
        }
    }
    
    /**
     * Evaluates a 5-card poker hand and returns detailed score
     */
    public HandScore evaluateDetailed(List<Card> hand) {
        if (hand.size() != 5) {
            throw new IllegalArgumentException("Hand must have exactly 5 cards");
        }
        
        this.cards = hand;
        this.analyzeHand();
        
        // Check in order from best to worst
        if (isRoyalFlush()) return createScore(HandRank.ROYAL_FLUSH);
        if (isStraightFlush()) return createScore(HandRank.STRAIGHT_FLUSH);
        if (isFourOfAKind()) return createScore(HandRank.FOUR_OF_A_KIND);
        if (isFullHouse()) return createScore(HandRank.FULL_HOUSE);
        if (isFlush()) return createScore(HandRank.FLUSH);
        if (isStraight()) return createScore(HandRank.STRAIGHT);
        if (isThreeOfAKind()) return createScore(HandRank.THREE_OF_A_KIND);
        if (isTwoPair()) return createScore(HandRank.TWO_PAIR);
        if (isOnePair()) return createScore(HandRank.ONE_PAIR);
        
        return createScore(HandRank.HIGH_CARD);
    }
    
    /**
     * Evaluates a 5-card poker hand
     */
    public HandRank evaluate(List<Card> hand) {
        return evaluateDetailed(hand).rank;
    }
    
    /**
     * Create score with kickers
     */
    private HandScore createScore(HandRank rank) {
        HandScore score = new HandScore(rank);
        score.kickers.addAll(getKickers());
        return score;
    }
    
    /**
     * Get kicker values in descending order
     */
    private List<Integer> getKickers() {
        List<Integer> kickers = new ArrayList<>();
        for (Rank rank : sortedRanks) {
            kickers.add(rank.getValue());
        }
        return kickers;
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
        HandScore score1 = evaluateDetailed(hand1);
        HandScore score2 = evaluateDetailed(hand2);
        return score1.compareTo(score2);
    }
}
