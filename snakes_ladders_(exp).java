import java.util.*;

class InvalidDiceException extends Exception {
    public InvalidDiceException(String msg) {
        super(msg);
    }
}

class Player {
    private int position = 0;

    public int getPosition() {
        return position;
    }

    public void move(int steps) {
        position += steps;
    }

    public void setPosition(int pos) {
        position = pos;
    }
}

class SnakeLadderGame {
    private Map<Integer, Integer> snakes = new HashMap<>();
    private Map<Integer, Integer> ladders = new HashMap<>();
    private final int WIN_POS = 100;
    private Scanner sc = new Scanner(System.in);

    public SnakeLadderGame() {
        snakes.put(99, 54);
        snakes.put(70, 55);
        snakes.put(52, 42);

        ladders.put(4, 25);
        ladders.put(33, 49);
        ladders.put(50, 69);
    }

    private int getDice() throws InvalidDiceException {
        System.out.print("Enter dice (1-6): ");

        try {
            int dice = Integer.parseInt(sc.next());

            if (dice < 1 || dice > 6)
                throw new InvalidDiceException("Dice must be between 1 and 6.");

            return dice;

        } catch (NumberFormatException e) {
            throw new InvalidDiceException("Only numbers allowed.");
        }
    }

    public void play() {
        Player p = new Player();

        while (p.getPosition() < WIN_POS) {

            try {
                int dice = getDice();
                p.move(dice);
                System.out.println("Moved to: " + p.getPosition());

                if (snakes.containsKey(p.getPosition()))
                    p.setPosition(snakes.get(p.getPosition()));

                if (ladders.containsKey(p.getPosition()))
                    p.setPosition(ladders.get(p.getPosition()));

                System.out.println("Current: " + p.getPosition());
            }
            catch (InvalidDiceException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        System.out.println("You reached 100! You win!");
    }
}

public class SnakeLadderException {
    public static void main(String[] args) {
        SnakeLadderGame g = new SnakeLadderGame();
        g.play();
    }
}
