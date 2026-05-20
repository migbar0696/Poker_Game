import gui.GameWindow;
import gui.GameController;
import game.PokerGame;
import model.Player;
import java.util.*;

/**
 * Main entry point for the poker game
 */
public class Main {
    public static void main(String[] args) {
        // Create players
        List<Player> players = new ArrayList<>();
        players.add(new Player("Alice", 1000));
        players.add(new Player("Bob", 1000));
        players.add(new Player("Charlie", 1000));
        
        // Create game
        PokerGame game = new PokerGame(players);
        
        // Create window
        GameWindow window = new GameWindow();
        
        // Create controller (connects GUI to game logic)
        GameController controller = new GameController(game, window);
        
        // Show window
        window.setVisible(true);
        
        System.out.println("Poker game started!");
        System.out.println("Players: " + players.size());
    }
}
