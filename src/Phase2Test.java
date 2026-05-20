import model.*;

public class Phase2Test {
    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("PHASE 2: PLAYER MANAGEMENT TEST");
        System.out.println("=".repeat(60));
        
        // Create players
        Player player1 = new Player("Alice", 1000);
        Player player2 = new Player("Bob", 1000);
        Player player3 = new Player("Charlie", 1000);
        
        System.out.println("\n[TEST 1] Player Creation");
        System.out.println(player1);
        System.out.println(player2);
        System.out.println(player3);
        
        // Deal cards
        System.out.println("\n[TEST 2] Dealing Cards");
        Deck deck = new Deck();
        deck.shuffle();
        
        player1.addCard(deck.dealCard());
        player1.addCard(deck.dealCard());
        player2.addCard(deck.dealCard());
        player2.addCard(deck.dealCard());
        player3.addCard(deck.dealCard());
        player3.addCard(deck.dealCard());
        
        System.out.println(player1.getName() + " hand: " + player1.getHand());
        System.out.println(player2.getName() + " hand: " + player2.getHand());
        System.out.println(player3.getName() + " hand: " + player3.getHand());
        
        // Betting
        System.out.println("\n[TEST 3] Betting");
        System.out.println("Before betting:");
        System.out.println("  " + player1.getName() + ": " + player1.getChips() + " chips");
        
        player1.bet(100);
        System.out.println("After betting 100:");
        System.out.println("  " + player1.getName() + ": " + player1.getChips() + " chips, Current Bet: " + player1.getCurrentBet());
        
        // Folding
        System.out.println("\n[TEST 4] Folding");
        System.out.println("Player 2 folds");
        player2.fold();
        System.out.println("  " + player2.getName() + " folded: " + player2.hasFolded());
        System.out.println("  " + player2.getName() + " active: " + player2.isActive());
        
        // Winning pot
        System.out.println("\n[TEST 5] Winning Pot");
        int potAmount = 300;
        System.out.println("Player 3 wins pot of " + potAmount);
        System.out.println("Before: " + player3.getChips() + " chips");
        player3.winPot(potAmount);
        System.out.println("After: " + player3.getChips() + " chips");
        
        // Reset for new round
        System.out.println("\n[TEST 6] Reset for New Round");
        player1.resetForNewRound();
        player2.resetForNewRound();
        player3.resetForNewRound();
        System.out.println(player1);
        System.out.println(player2);
        System.out.println(player3);
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("PHASE 2 TEST COMPLETE");
        System.out.println("=".repeat(60));
    }
}
