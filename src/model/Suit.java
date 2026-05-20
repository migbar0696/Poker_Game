package model;

/**
 * ============================================================================
 * SUIT ENUM - Represents the four card suits in a deck
 * ============================================================================
 * 
 * WHAT IS AN ENUM?
 * An enum (enumeration) is a special Java type that contains a fixed set of
 * CONSTANT values. It's perfect for representing things that have a limited,
 * well-defined list of options.
 * 
 * WHY USE AN ENUM FOR SUITS?
 * There are EXACTLY 4 suits in a deck. We'll never need a 5th suit.
 * Using an enum ensures:
 * - We can only create these 4 suits (type-safe)
 * - The compiler catches mistakes if we try to use an invalid suit
 * - Code is clearer: card.getSuit() == Suit.HEARTS is readable
 * 
 * BEGINNER CONCEPT: Constants
 * A constant is a value that NEVER CHANGES. We use UPPERCASE names for constants.
 * ============================================================================
 */
public enum Suit {
    // These are the four enum constants. Each one represents one suit.
    HEARTS,
    DIAMONDS,
    CLUBS,
    SPADES;
    
    // Optional: Override toString() to display suits nicely
    @Override
    public String toString() {
        // Convert "HEARTS" to "♥" for display
        switch (this) {
            case HEARTS:
                return "♥";  // Heart symbol
            case DIAMONDS:
                return "♦";  // Diamond symbol
            case CLUBS:
                return "♣";  // Club symbol
            case SPADES:
                return "♠";  // Spade symbol
            default:
                return "";
        }
    }
}

/**
 * LEARNING QUESTIONS:
 * 1. Why would using plain Strings ("HEARTS", "DIAMONDS") be worse than enums?
 *    Answer: You could misspell it as "HEART" and the error would only appear at runtime!
 * 
 * 2. Could we add methods to enums?
 *    Answer: YES! Enums are full classes. We added toString() above.
 * 
 * 3. Can we create a new Suit.PURPLE if we wanted?
 *    Answer: NO! Only the 4 defined values can exist. This is the POWER of enums!
 */
