import java.util.Scanner;

public class SnakeLadderBasic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int player = 0;        // player position starts at 0
        int winPos = 100;

        // snakes
        int s1 = 99, s1_to = 54;
        int s2 = 70, s2_to = 55;
        int s3 = 52, s3_to = 42;

        // ladders
        int l1 = 4,  l1_to = 25;
        int l2 = 33, l2_to = 49;
        int l3 = 50, l3_to = 69;

        while (player < winPos) {
            System.out.print("Enter dice value (1-6): ");
            int dice = sc.nextInt();

            // move
            if (dice >= 1 && dice <= 6) {
                player = player + dice;
                System.out.println("You moved to: " + player);

                // snakes
                if (player == s1) player = s1_to;
                if (player == s2) player = s2_to;
                if (player == s3) player = s3_to;

                // ladders
                if (player == l1) player = l1_to;
                if (player == l2) player = l2_to;
                if (player == l3) player = l3_to;

                System.out.println("Current: " + player);
            } else {
                System.out.println("Invalid! Enter 1-6.");
            }
        }

        System.out.println("You Reached 100! You Win!");
    }
}
