import game.BettingManager;
import game.Pot;
import model.Player;
import java.util.*;

public class Phase4Test {
    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("PHASE 4: BETTING MANAGER TEST");
        System.out.println("=".repeat(60));
        
        // Create players
        List<Player> players = new ArrayList<>();
        players.add(new Player("Alice", 1000));
        players.add(new Player("Bob", 1000));
        players.add(new Player("Charlie", 1000));
        
        // Create betting manager
        BettingManager bettingMgr = new BettingManager(players, 10); // $10 small blind
        
        System.out.println("\n[TEST 1] Initial Setup");
        for (Player p : players) {
            System.out.println(p.getName() + ": " + p.getChips() + " chips");
        }
        
        // Post blinds
        System.out.println("\n[TEST 2] Post Blinds");
        bettingMgr.postBlinds(players.get(0), players.get(1));
        System.out.println("Small blind (Alice): " + players.get(0).getChips() + " chips");
        System.out.println("Big blind (Bob): " + players.get(1).getChips() + " chips");
        System.out.println("Pot: " + bettingMgr.getPot().getTotal());
        
        // Player calls
        System.out.println("\n[TEST 3] Charlie Calls");
        bettingMgr.playerCall(players.get(2));
        System.out.println("Charlie: " + players.get(2).getChips() + " chips");
        System.out.println("Pot: " + bettingMgr.getPot().getTotal());
        
        // Player raises
        System.out.println("\n[TEST 4] Alice Raises 20");
        bettingMgr.playerRaise(players.get(0), 20);
        System.out.println("Alice: " + players.get(0).getChips() + " chips");
        System.out.println("Current bet: " + bettingMgr.getCurrentBet());
        System.out.println("Pot: " + bettingMgr.getPot().getTotal());
        
        // Player folds
        System.out.println("\n[TEST 5] Bob Folds");
        bettingMgr.playerFold(players.get(1));
        System.out.println("Bob folded: " + players.get(1).hasFolded());
        System.out.println("Active players: " + bettingMgr.getActivePlayers());
        
        // Distribute winnings
        System.out.println("\n[TEST 6] Distribute Pot to Alice");
        System.out.println("Before: Alice has " + players.get(0).getChips() + " chips");
        bettingMgr.distributeWinnings(players.get(0));
        System.out.println("After: Alice has " + players.get(0).getChips() + " chips");
        System.out.println("Pot: " + bettingMgr.getPot().getTotal());
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("PHASE 4 TEST COMPLETE");
        System.out.println("=".repeat(60));
    }
}
