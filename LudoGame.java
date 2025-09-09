import java.util.*;

public class LudoGame {
    private static final int WINNING_POSITION = 57;
    private static final int NUM_PLAYERS = 4;
    private static final int TOKENS_PER_PLAYER = 4;
    private Random random = new Random();

    private class Token {
        int position;
        boolean inHome;

        Token() {
            position = 0; // 0 means "at home"
            inHome = true;
        }
    }

    private class Player {
        String name;
        Token[] tokens = new Token[TOKENS_PER_PLAYER];

        Player(String name) {
            this.name = name;
            for (int i = 0; i < TOKENS_PER_PLAYER; i++) {
                tokens[i] = new Token();
            }
        }

        boolean hasAllTokensHome() {
            for (Token t : tokens) {
                if (!t.inHome) return false;
            }
            return true;
        }

        boolean hasAllTokensFinished() {
            for (Token t : tokens) {
                if (t.position != WINNING_POSITION) return false;
            }
            return true;
        }
    }

    private Player[] players = new Player[NUM_PLAYERS];
    private int currentPlayer = 0;

    public LudoGame() {
        players[0] = new Player("Red");
        players[1] = new Player("Green");
        players[2] = new Player("Yellow");
        players[3] = new Player("Blue");
    }

    private int rollDice() {
        return random.nextInt(6) + 1;
    }

    private void playTurn(Player player) {
        System.out.println(player.name + "'s turn.");
        int dice = rollDice();
        System.out.println("Rolled: " + dice);

        List<Integer> movable = new ArrayList<>();
        for (int i = 0; i < TOKENS_PER_PLAYER; i++) {
            Token t = player.tokens[i];
            if (t.inHome && dice == 6) {
                movable.add(i);
            } else if (!t.inHome && t.position + dice <= WINNING_POSITION) {
                movable.add(i);
            }
        }

        if (movable.isEmpty()) {
            System.out.println("No tokens can be moved.");
            return;
        }

        // For simplicity, move the first movable token
        int tokenIndex = movable.get(0);
        Token t = player.tokens[tokenIndex];

        if (t.inHome && dice == 6) {
            t.inHome = false;
            t.position = 1;
            System.out.println("Token " + (tokenIndex + 1) + " enters the board.");
        } else if (!t.inHome) {
            t.position += dice;
            System.out.println("Token " + (tokenIndex + 1) + " moves to position " + t.position);
            if (t.position == WINNING_POSITION) {
                System.out.println("Token " + (tokenIndex + 1) + " finished!");
            }
        }

        // If dice == 6, player gets another turn
        if (dice == 6) {
            playTurn(player);
        }
    }

    public void startGame() {
        while (true) {
            Player player = players[currentPlayer];
            if (!player.hasAllTokensFinished()) {
                playTurn(player);
            } else {
                System.out.println(player.name + " has finished all tokens!");
                break;
            }
            currentPlayer = (currentPlayer + 1) % NUM_PLAYERS;
        }
        System.out.println("Game Over!");
    }

    public static void main(String[] args) {
        LudoGame game = new LudoGame();
        game.startGame();
    }
}