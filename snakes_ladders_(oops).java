import java.util.*;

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

    public SnakeLadderGame() {
        // snakes
        snakes.put(99, 54);
        snakes.put(70, 55);
        snakes.put(52, 42);

        // ladders
        ladders.put(4, 25);
        ladders.put(33, 49);
        ladders.put(50, 69);
    }

    public void play() {
        Scanner sc = new Scanner(System.in);
        Player p = new Player();

        while (p.getPosition() < WIN_POS) {
            System.out.print("Enter dice (1-6): ");
            int dice = sc.nextInt();

            if (dice >= 1 && dice <= 6) {
                p.move(dice);
                System.out.println("Moved to: " + p.getPosition());

                // check snakes
                if (snakes.containsKey(p.getPosition()))
                    p.setPosition(snakes.get(p.getPosition()));

                // check ladders
                if (ladders.containsKey(p.getPosition()))
                    p.setPosition(ladders.get(p.getPosition()));

                System.out.println("Current: " + p.getPosition());
            } else {
                System.out.println("Invalid dice.");
            }
        }

        System.out.println("You reached 100! You win!");
    }
}

public class SnakeLadderOOP {
    public static void main(String[] args) {
        SnakeLadderGame game = new SnakeLadderGame();
        game.play();
    }
}
