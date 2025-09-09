package in.stl.staticdecay2;

/**
 * The main entry point for the Static Decay 2 application.
 */
public class Main {

    /**
     * The main method which starts the game.
     *
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        GameLogic game = new GameLogic();
        game.run();
    }
}
