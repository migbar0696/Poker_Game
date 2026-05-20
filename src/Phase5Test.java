import game.PokerGame;
import model.Player;
import java.util.*;

public class Phase5Test {
    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("PHASE 5: GAME CONTROLLER TEST");
        System.out.println("=".repeat(60));
        
        // Create players
        List<Player> players = new ArrayList<>();
        players.add(new Player("Alice", 1000));
        players.add(new Player("Bob", 1000));
        players.add(new Player("Charlie", 1000));
        
        // Create game
        PokerGame game = new PokerGame(players);
        
        System.out.println("\n[TEST 1] Start Round");
        game.startRound();
        System.out.println("Game stage: " + game.getCurrentStage());
        System.out.println("Community cards: " + game.getCommunityCards().size());
        
        for (Player p : game.getPlayers()) {
            System.out.println(p.getName() + " hole cards: " + p.getHand().size());
        }
        
        // Move to flop
        System.out.println("\n[TEST 2] Deal Flop");
        game.nextStage();
        System.out.println("Game stage: " + game.getCurrentStage());
        System.out.println("Community cards: " + game.getCommunityCards());
        System.out.println("Community cards count: " + game.getCommunityCards().size());
        
        // Move to turn
        System.out.println("\n[TEST 3] Deal Turn");
        game.nextStage();
        System.out.println("Game stage: " + game.getCurrentStage());
        System.out.println("Community cards: " + game.getCommunityCards());
        System.out.println("Community cards count: " + game.getCommunityCards().size());
        
        // Move to river
        System.out.println("\n[TEST 4] Deal River");
        game.nextStage();
        System.out.println("Game stage: " + game.getCurrentStage());
        System.out.println("Community cards: " + game.getCommunityCards());
        System.out.println("Community cards count: " + game.getCommunityCards().size());
        
        // Showdown
        System.out.println("\n[TEST 5] Showdown");
        game.nextStage();
        System.out.println("Game stage: " + game.getCurrentStage());
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("PHASE 5 TEST COMPLETE");
        System.out.println("=".repeat(60));
    }
}
