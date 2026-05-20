import game.HandEvaluator;
import game.HandRank;
import model.*;
import java.util.*;

public class Phase3Test {
    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("PHASE 3: HAND EVALUATION TEST");
        System.out.println("=".repeat(60));
        
        HandEvaluator evaluator = new HandEvaluator();
        
        // Test 1: High Card
        System.out.println("\n[TEST 1] High Card");
        List<Card> highCard = Arrays.asList(
            new Card(Rank.ACE, Suit.HEARTS),
            new Card(Rank.KING, Suit.DIAMONDS),
            new Card(Rank.QUEEN, Suit.CLUBS),
            new Card(Rank.JACK, Suit.SPADES),
            new Card(Rank.NINE, Suit.HEARTS)
        );
        System.out.println("Hand: " + highCard);
        System.out.println("Rank: " + evaluator.evaluate(highCard));
        
        // Test 2: One Pair
        System.out.println("\n[TEST 2] One Pair");
        List<Card> onePair = Arrays.asList(
            new Card(Rank.ACE, Suit.HEARTS),
            new Card(Rank.ACE, Suit.DIAMONDS),
            new Card(Rank.KING, Suit.CLUBS),
            new Card(Rank.QUEEN, Suit.SPADES),
            new Card(Rank.JACK, Suit.HEARTS)
        );
        System.out.println("Hand: " + onePair);
        System.out.println("Rank: " + evaluator.evaluate(onePair));
        
        // Test 3: Two Pair
        System.out.println("\n[TEST 3] Two Pair");
        List<Card> twoPair = Arrays.asList(
            new Card(Rank.ACE, Suit.HEARTS),
            new Card(Rank.ACE, Suit.DIAMONDS),
            new Card(Rank.KING, Suit.CLUBS),
            new Card(Rank.KING, Suit.SPADES),
            new Card(Rank.QUEEN, Suit.HEARTS)
        );
        System.out.println("Hand: " + twoPair);
        System.out.println("Rank: " + evaluator.evaluate(twoPair));
        
        // Test 4: Three of a Kind
        System.out.println("\n[TEST 4] Three of a Kind");
        List<Card> threeOfAKind = Arrays.asList(
            new Card(Rank.ACE, Suit.HEARTS),
            new Card(Rank.ACE, Suit.DIAMONDS),
            new Card(Rank.ACE, Suit.CLUBS),
            new Card(Rank.KING, Suit.SPADES),
            new Card(Rank.QUEEN, Suit.HEARTS)
        );
        System.out.println("Hand: " + threeOfAKind);
        System.out.println("Rank: " + evaluator.evaluate(threeOfAKind));
        
        // Test 5: Straight
        System.out.println("\n[TEST 5] Straight");
        List<Card> straight = Arrays.asList(
            new Card(Rank.ACE, Suit.HEARTS),
            new Card(Rank.KING, Suit.DIAMONDS),
            new Card(Rank.QUEEN, Suit.CLUBS),
            new Card(Rank.JACK, Suit.SPADES),
            new Card(Rank.TEN, Suit.HEARTS)
        );
        System.out.println("Hand: " + straight);
        System.out.println("Rank: " + evaluator.evaluate(straight));
        
        // Test 6: Flush
        System.out.println("\n[TEST 6] Flush");
        List<Card> flush = Arrays.asList(
            new Card(Rank.ACE, Suit.HEARTS),
            new Card(Rank.KING, Suit.HEARTS),
            new Card(Rank.QUEEN, Suit.HEARTS),
            new Card(Rank.JACK, Suit.HEARTS),
            new Card(Rank.NINE, Suit.HEARTS)
        );
        System.out.println("Hand: " + flush);
        System.out.println("Rank: " + evaluator.evaluate(flush));
        
        // Test 7: Full House
        System.out.println("\n[TEST 7] Full House");
        List<Card> fullHouse = Arrays.asList(
            new Card(Rank.ACE, Suit.HEARTS),
            new Card(Rank.ACE, Suit.DIAMONDS),
            new Card(Rank.ACE, Suit.CLUBS),
            new Card(Rank.KING, Suit.SPADES),
            new Card(Rank.KING, Suit.HEARTS)
        );
        System.out.println("Hand: " + fullHouse);
        System.out.println("Rank: " + evaluator.evaluate(fullHouse));
        
        // Test 8: Four of a Kind
        System.out.println("\n[TEST 8] Four of a Kind");
        List<Card> fourOfAKind = Arrays.asList(
            new Card(Rank.ACE, Suit.HEARTS),
            new Card(Rank.ACE, Suit.DIAMONDS),
            new Card(Rank.ACE, Suit.CLUBS),
            new Card(Rank.ACE, Suit.SPADES),
            new Card(Rank.KING, Suit.HEARTS)
        );
        System.out.println("Hand: " + fourOfAKind);
        System.out.println("Rank: " + evaluator.evaluate(fourOfAKind));
        
        // Test 9: Straight Flush
        System.out.println("\n[TEST 9] Straight Flush");
        List<Card> straightFlush = Arrays.asList(
            new Card(Rank.ACE, Suit.HEARTS),
            new Card(Rank.KING, Suit.HEARTS),
            new Card(Rank.QUEEN, Suit.HEARTS),
            new Card(Rank.JACK, Suit.HEARTS),
            new Card(Rank.TEN, Suit.HEARTS)
        );
        System.out.println("Hand: " + straightFlush);
        System.out.println("Rank: " + evaluator.evaluate(straightFlush));
        
        // Test 10: Royal Flush
        System.out.println("\n[TEST 10] Royal Flush");
        List<Card> royalFlush = Arrays.asList(
            new Card(Rank.ACE, Suit.SPADES),
            new Card(Rank.KING, Suit.SPADES),
            new Card(Rank.QUEEN, Suit.SPADES),
            new Card(Rank.JACK, Suit.SPADES),
            new Card(Rank.TEN, Suit.SPADES)
        );
        System.out.println("Hand: " + royalFlush);
        System.out.println("Rank: " + evaluator.evaluate(royalFlush));
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("PHASE 3 TEST COMPLETE");
        System.out.println("=".repeat(60));
    }
}
