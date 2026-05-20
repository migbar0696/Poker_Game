package model;

import java.util.ArrayList;
import java.util.Collections;

/**
 * ============================================================================
 * DECK CLASS - Manages a full poker deck
 * ============================================================================
 * 
 * WHAT DOES A DECK DO?
 * A deck:
 * 1. Creates all 52 unique cards (4 suits × 13 ranks)
 * 2. Shuffles them randomly
 * 3. Allows us to "deal" cards (remove from deck and give to players)
 * 4. Can be reset to start a new game
 * 
 * COLLECTIONS FRAMEWORK:
 * We use ArrayList<Card> to store cards.
 * ArrayList is a DYNAMIC ARRAY - it grows as we add items.
 * 
 * WHY NOT A REGULAR ARRAY?
 * - Arrays have fixed size: int[] numbers = new int[5];
 * - ArrayLists grow/shrink automatically
 * - ArrayList has built-in methods: add(), remove(), get(), size()
 * ============================================================================
 */
public class Deck {
    
    // ========== FIELD ==========
    // This ArrayList stores all cards currently in the deck
    // As we deal cards, we remove them from this list
    private ArrayList<Card> cards;
    
    // ========== CONSTRUCTOR ==========
    // Creates a new deck and initializes all 52 cards
    public Deck() {
        // Create a new ArrayList to hold cards
        // The <Card> syntax means "this ArrayList holds Card objects"
        this.cards = new ArrayList<Card>();
        
        // Create all 52 cards (4 suits × 13 ranks)
        this.initializeDeck();
    }
    
    // ========== INITIALIZATION METHOD ==========
    // Creates all 52 unique cards in the deck
    private void initializeDeck() {
        // LOOP 1: Go through each suit
        for (Suit suit : Suit.values()) {
            // Suit.values() returns an array of ALL suit constants
            // [HEARTS, DIAMONDS, CLUBS, SPADES]
            
            // LOOP 2: Go through each rank
            for (Rank rank : Rank.values()) {
                // Rank.values() returns an array of ALL rank constants
                // [TWO, THREE, ..., KING, ACE]
                
                // Create a new card with this suit+rank combination
                Card card = new Card(rank, suit);
                
                // Add it to our deck
                this.cards.add(card);
                
                // After all iterations:
                // - First iteration of suit loop: adds 2♥, 3♥, 4♥, ..., A♥
                // - Second iteration: adds 2♦, 3♦, 4♦, ..., A♦
                // - And so on...
                // Result: 52 unique cards
            }
        }
    }
    
    // ========== SHUFFLE METHOD ==========
    // Randomizes the order of cards in the deck
    // Called at the start of each game
    public void shuffle() {
        // Collections.shuffle() uses a RandomGenerator to reorder the list
        // This ensures fair, random dealing
        Collections.shuffle(this.cards);
    }
    
    // ========== DEAL METHOD ==========
    // Removes the top card from the deck and returns it
    // Used when giving cards to players
    public Card dealCard() {
        // Check if the deck is empty
        if (this.cards.isEmpty()) {
            // Return null if no cards left (bad practice, but fine for learning)
            // In production code, we'd throw an exception
            return null;
        }
        
        // Remove the last card from the deck and return it
        // Why the last card? It's efficient - O(1) constant time
        // (Removing the first card would require shifting all other cards - O(n))
        int lastIndex = this.cards.size() - 1;
        return this.cards.remove(lastIndex);
    }
    
    // ========== RESET METHOD ==========
    // Clears the deck and creates 52 fresh cards for a new game
    public void reset() {
        // Clear the ArrayList (remove all cards)
        this.cards.clear();
        
        // Create all 52 cards again
        this.initializeDeck();
    }
    
    // ========== QUERY METHOD ==========
    // Returns how many cards are still in the deck
    // Useful for checking if the deck is empty
    public int cardsRemaining() {
        return this.cards.size();
    }
    
    // ========== INFO METHOD ==========
    // Returns a string representation of the deck (mostly for debugging)
    @Override
    public String toString() {
        return "Deck with " + this.cardsRemaining() + " cards remaining";
    }
}

/**
 * LEARNING QUESTIONS:
 * 
 * 1. Why use ArrayList instead of a regular array?
 *    Answer: We need to REMOVE cards as we deal them.
 *    ArrayList.remove() is built-in; with arrays we'd have to manage manually.
 * 
 * 2. Why use Collections.shuffle() instead of writing our own?
 *    Answer: The Java standard library already has a tested, well-designed shuffle.
 *    No need to reinvent the wheel! This is called DRY principle: Don't Repeat Yourself.
 * 
 * 3. Why remove from the LAST index instead of the FIRST?
 *    Answer: Efficiency! Removing the last item is O(1) - instant.
 *    Removing the first item is O(n) - requires shifting everything else.
 *    Always consider performance!
 * 
 * 4. What does "for (Suit suit : Suit.values())" mean?
 *    Answer: This is an ENHANCED FOR LOOP (for-each loop).
 *    It iterates through each element. It's cleaner than:
 *    for (int i = 0; i < Suit.values().length; i++)
 * 
 * 5. Why is initializeDeck() private instead of public?
 *    Answer: It's an INTERNAL method - the Deck manages its own initialization.
 *    Other classes shouldn't call initializeDeck() directly - only reset() should!
 *    This is ENCAPSULATION.
 * 
 * TESTING IDEAS:
 * - Create a new Deck and print its toString()
 * - Call shuffle() and verify the order changed
 * - Call dealCard() multiple times and check the count decreases
 * - Try to deal more than 52 cards - what happens?
 */
