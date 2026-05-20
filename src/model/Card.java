package model;

/**
 * ============================================================================
 * CARD CLASS - Represents a single playing card
 * ============================================================================
 * 
 * WHAT IS A CARD?
 * A card is the combination of TWO things:
 * 1. A SUIT (Hearts, Diamonds, Clubs, Spades)
 * 2. A RANK (Two through Ace)
 * 
 * So "Ace of Spades" = Rank.ACE + Suit.SPADES
 * And "Two of Hearts" = Rank.TWO + Suit.HEARTS
 * 
 * DESIGN PRINCIPLE: COMPOSITION
 * We're "composing" a Card from a Suit and a Rank.
 * This is better than inheritance because a Card IS-A Suit+Rank, not a Suit.
 * 
 * IMMUTABILITY:
 * Notice we use "final" for both suit and rank.
 * This means once a card is created, IT CANNOT CHANGE.
 * A card is always Ace of Spades - it never becomes something else.
 * This prevents bugs and makes the card "thread-safe" (safe to use in multiple threads).
 * ============================================================================
 */
public class Card {
    
    // ========== FIELDS ==========
    // These store the card's identifying information
    // "final" means they CANNOT BE CHANGED after the constructor
    private final Suit suit;
    private final Rank rank;
    
    // ========== CONSTRUCTOR ==========
    // WHAT DOES A CONSTRUCTOR DO?
    // It creates and initializes a new object.
    // It runs ONCE when you create a new Card.
    // 
    // EXAMPLE USAGE:
    // Card aceOfSpades = new Card(Rank.ACE, Suit.SPADES);
    // Now 'aceOfSpades' is a real Card object
    public Card(Rank rank, Suit suit) {
        // Store the rank and suit for later use
        this.rank = rank;
        this.suit = suit;
        
        // Note: We use "this" to mean "this object's field"
        // so "this.rank = rank" means "set THIS Card's rank field to the rank parameter"
    }
    
    // ========== GETTER METHODS ==========
    // These allow OTHER CLASSES to read the card's values
    // We use getters instead of public fields for ENCAPSULATION
    // (hiding internal details and protecting data)
    
    /**
     * Returns the suit of this card
     * @return the Suit (HEARTS, DIAMONDS, CLUBS, or SPADES)
     */
    public Suit getSuit() {
        return this.suit;
    }
    
    /**
     * Returns the rank of this card
     * @return the Rank (TWO through ACE)
     */
    public Rank getRank() {
        return this.rank;
    }
    
    // ========== DISPLAY METHOD ==========
    // Converts the card to a readable string
    // EXAMPLE OUTPUT: "A♠" (Ace of Spades)
    // Or: "K♥" (King of Hearts)
    @Override
    public String toString() {
        // rank.toString() returns "A", "K", "Q", "J", or "2"-"10"
        // suit.toString() returns "♠", "♥", "♦", "♣"
        return rank.toString() + suit.toString();
    }
    
    // ========== COMPARISON METHOD ==========
    // Compares two cards to see if they're identical
    @Override
    public boolean equals(Object obj) {
        // First check: is 'obj' actually a Card?
        // This prevents crashes if someone compares a Card to something else
        if (!(obj instanceof Card)) {
            return false;  // Not a Card, so they can't be equal
        }
        
        // Cast 'obj' to a Card so we can access its fields
        Card other = (Card) obj;
        
        // Two cards are equal if they have the same suit AND rank
        return this.suit == other.suit && this.rank == other.rank;
    }
    
    // ========== HASH CODE METHOD ==========
    // Used when storing Cards in HashMaps or HashSets
    // Not critical for now, but good practice
    @Override
    public int hashCode() {
        // Combine suit and rank into a single unique number
        return (suit.ordinal() * 13) + rank.getValue();
    }
}

/**
 * LEARNING QUESTIONS:
 * 
 * 1. Why use getters instead of just making fields public?
 *    Answer: ENCAPSULATION - if we ever need to validate or modify access,
 *    we can do it in the getter. Plus, it's a Java convention.
 * 
 * 2. Why mark fields as "final"?
 *    Answer: IMMUTABILITY - once created, a card never changes. This prevents bugs.
 * 
 * 3. What's the difference between "==" and "equals()" for objects?
 *    Answer: "==" checks if they're the SAME object (same memory location)
 *    "equals()" checks if they have the SAME VALUES
 *    Use equals() for comparing card values!
 * 
 * 4. Why override equals() and hashCode() together?
 *    Answer: They must be consistent. If two objects are equal, they must have
 *    the same hash code. This is required for HashMaps/HashSets to work correctly.
 */
