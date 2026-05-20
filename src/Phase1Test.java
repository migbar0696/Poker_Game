import model.*;

/**
 * ============================================================================
 * PHASE 1 TEST PROGRAM - Card System Demo
 * ============================================================================
 * 
 * This program demonstrates how to use the Card, Deck, Suit, and Rank classes.
 * Run this to verify that Phase 1 is working correctly.
 * 
 * WHAT WE'LL DO:
 * 1. Create a new deck
 * 2. Display the deck status
 * 3. Shuffle the deck
 * 4. Deal some cards
 * 5. Verify card properties
 * ============================================================================
 */
public class Phase1Test {
    
    public static void main(String[] args) {
        System.out.println("=" .repeat(60));
        System.out.println("PHASE 1: CARD SYSTEM DEMONSTRATION");
        System.out.println("=" .repeat(60));
        
        // ========== TEST 1: CREATE A DECK ==========
        System.out.println("\n[TEST 1] Creating a new deck...");
        Deck deck = new Deck();
        System.out.println("✓ Deck created: " + deck);
        System.out.println("  Cards remaining: " + deck.cardsRemaining());
        
        // ========== TEST 2: SHUFFLE THE DECK ==========
        System.out.println("\n[TEST 2] Shuffling the deck...");
        deck.shuffle();
        System.out.println("✓ Deck shuffled!");
        System.out.println("  Cards remaining: " + deck.cardsRemaining());
        
        // ========== TEST 3: DEAL AND DISPLAY CARDS ==========
        System.out.println("\n[TEST 3] Dealing 5 cards and displaying them...");
        for (int i = 0; i < 5; i++) {
            Card card = deck.dealCard();
            
            // Display the card information
            System.out.println("  Card " + (i + 1) + ": " + card);
            System.out.println("    → Rank: " + card.getRank() + 
                             " (value: " + card.getRank().getValue() + ")");
            System.out.println("    → Suit: " + card.getSuit());
        }
        System.out.println("  Cards remaining: " + deck.cardsRemaining());
        
        // ========== TEST 4: CARD COMPARISON ==========
        System.out.println("\n[TEST 4] Testing card equality...");
        Card aceOfSpades1 = new Card(Rank.ACE, Suit.SPADES);
        Card aceOfSpades2 = new Card(Rank.ACE, Suit.SPADES);
        Card kingOfHearts = new Card(Rank.KING, Suit.HEARTS);
        
        System.out.println("  Card 1: " + aceOfSpades1);
        System.out.println("  Card 2: " + aceOfSpades2);
        System.out.println("  Card 3: " + kingOfHearts);
        System.out.println("  Card 1 equals Card 2? " + aceOfSpades1.equals(aceOfSpades2));
        System.out.println("  Card 1 equals Card 3? " + aceOfSpades1.equals(kingOfHearts));
        
        // ========== TEST 5: RANK COMPARISON (FOR POKER) ==========
        System.out.println("\n[TEST 5] Comparing rank values (important for poker)...");
        System.out.println("  ACE value: " + Rank.ACE.getValue());
        System.out.println("  KING value: " + Rank.KING.getValue());
        System.out.println("  FIVE value: " + Rank.FIVE.getValue());
        System.out.println("  Is ACE > KING? " + (Rank.ACE.getValue() > Rank.KING.getValue()));
        System.out.println("  Is KING > FIVE? " + (Rank.KING.getValue() > Rank.FIVE.getValue()));
        
        // ========== TEST 6: RESET DECK ==========
        System.out.println("\n[TEST 6] Resetting the deck for a new game...");
        System.out.println("  Before reset: " + deck.cardsRemaining() + " cards");
        deck.reset();
        System.out.println("  After reset: " + deck.cardsRemaining() + " cards");
        System.out.println("✓ Deck reset successfully!");
        
        // ========== SUMMARY ==========
        System.out.println("\n" + "=" .repeat(60));
        System.out.println("PHASE 1 TEST COMPLETE!");
        System.out.println("=" .repeat(60));
        System.out.println("\nKey Takeaways:");
        System.out.println("✓ Cards have a Rank and a Suit");
        System.out.println("✓ Rank has a numeric value (2-14) for comparison");
        System.out.println("✓ Decks contain exactly 52 cards (4 suits × 13 ranks)");
        System.out.println("✓ We can shuffle and deal cards");
        System.out.println("✓ We can compare cards for equality");
        System.out.println("\nReady for PHASE 2: Players!");
    }
}

/**
 * LEARNING REFLECTION:
 * 
 * After running this test, ask yourself:
 * 1. How many unique cards can a deck have? (Answer: 52)
 * 2. Why is ACE's value 14 instead of 1? (Poker convention - ACE is highest)
 * 3. What happens if we try to deal 60 cards? (It returns null after 52)
 * 4. Why is CardComparison important for poker? (To determine winners)
 * 
 * WHAT TO EXPERIMENT WITH:
 * - Change Rank values and see what breaks
 * - Create custom cards and print them
 * - Try to add a 53rd card to a deck
 * - Compare different card combinations
 */
