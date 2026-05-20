package model;

/**
 * ============================================================================
 * RANK ENUM - Represents the 13 card ranks in a deck
 * ============================================================================
 * 
 * WHAT ARE RANKS?
 * Ranks are the "values" of cards: TWO, THREE, FOUR... JACK, QUEEN, KING, ACE
 * There are 13 different ranks in a standard deck.
 * 
 * WHY STORE NUMERIC VALUE?
 * In poker, we need to compare ranks:
 * - Is a KING higher than a QUEEN? (Yes, numerically 13 > 12)
 * - Is an ACE higher than a KING? (Yes, numerically 14 > 13)
 * 
 * By storing the numeric value, we can use math to compare cards!
 * This will be ESSENTIAL when we evaluate poker hands.
 * 
 * ENUM WITH FIELDS:
 * Enums can have fields (variables) just like regular classes.
 * Each enum value can have different field values.
 * ============================================================================
 */
public enum Rank {
    // Format: RANK_NAME(numeric_value)
    // The numeric values let us compare ranks mathematically
    TWO(2),
    THREE(3),
    FOUR(4),
    FIVE(5),
    SIX(6),
    SEVEN(7),
    EIGHT(8),
    NINE(9),
    TEN(10),
    JACK(11),
    QUEEN(12),
    KING(13),
    ACE(14);  // ACE is highest value
    
    // ========== ENUM FIELD ==========
    // Every rank has a numeric value stored here
    private final int value;
    
    // ========== ENUM CONSTRUCTOR ==========
    // Called once for EACH enum constant above
    // When we write "TWO(2)", this constructor is called with value=2
    Rank(int value) {
        this.value = value;
    }
    
    // ========== GETTER METHOD ==========
    // Allows other classes to get this rank's numeric value
    public int getValue() {
        return this.value;
    }
    
    // ========== DISPLAY METHOD ==========
    // Converts "JACK" to "J", "QUEEN" to "Q", etc. for card display
    @Override
    public String toString() {
        switch (this) {
            case TWO:
                return "2";
            case THREE:
                return "3";
            case FOUR:
                return "4";
            case FIVE:
                return "5";
            case SIX:
                return "6";
            case SEVEN:
                return "7";
            case EIGHT:
                return "8";
            case NINE:
                return "9";
            case TEN:
                return "10";
            case JACK:
                return "J";
            case QUEEN:
                return "Q";
            case KING:
                return "K";
            case ACE:
                return "A";
            default:
                return "";
        }
    }
}

/**
 * LEARNING QUESTIONS:
 * 
 * 1. Why do we use "final" in "private final int value"?
 *    Answer: final means this field CANNOT BE CHANGED after creation.
 *    Once TWO gets the value 2, it will always be 2.
 *    This prevents accidental bugs where someone changes a rank's value.
 * 
 * 2. Why not just use the enum's ordinal() method (which returns position)?
 *    Answer: Because ACE is position 12 (0-indexed) but should be value 14!
 *    We need explicit values for poker logic.
 * 
 * 3. Can we compare two Rank enums using getValue()?
 *    Example: if (rank1.getValue() > rank2.getValue())
 *    Answer: YES! This is exactly why we store numeric values!
 */
