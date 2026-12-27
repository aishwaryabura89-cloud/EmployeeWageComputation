
public class SnakeLadder {

    public static void main(String[] args) {

        System.out.println("Welcome to Snake and Ladder Game");

        // UC7: Two Players
        int player1Position = 0;
        int player2Position = 0;

        int diceRollCount = 0;

        int currentPlayer = 1;

        // Continue until one player reaches 100
        while (player1Position < 100 && player2Position < 100) {

            System.out.println("\nPlayer " + currentPlayer + "'s Turn");

            int dice = (int) (Math.random() * 6) + 1;

            diceRollCount++;

            System.out.println("Dice Rolled: " + dice);

            int option = (int) (Math.random() * 3);

            boolean ladder = false;

            int currentPosition;

            if (currentPlayer == 1) {
                currentPosition = player1Position;
            } else {
                currentPosition = player2Position;
            }

            switch (option) {

                case 0:
                    System.out.println("Option: No Play");
                    break;

                case 1:
                    System.out.println("Option: Ladder");

                    if (currentPosition + dice <= 100) {
                        currentPosition += dice;
                    } else {
                        System.out.println("Move exceeds 100. Stay at same position.");
                    }

                    ladder = true;
                    break;

                case 2:
                    System.out.println("Option: Snake");

                    currentPosition -= dice;

                    if (currentPosition < 0) {
                        currentPosition = 0;
                    }
                    break;
            }

            // Update the current player's position
            if (currentPlayer == 1) {
                player1Position = currentPosition;
            } else {
                player2Position = currentPosition;
            }

            System.out.println("Player 1 Position: " + player1Position);
            System.out.println("Player 2 Position: " + player2Position);

            // Ladder gives another turn
            if (!ladder) {

                if (currentPlayer == 1) {
                    currentPlayer = 2;
                } else {
                    currentPlayer = 1;
                }
            }
        }

        // Declare Winner
        System.out.println("\n----- Game Over -----");

        if (player1Position == 100) {
            System.out.println("Player 1 Wins!");
        } else {
            System.out.println("Player 2 Wins!");
        }

        System.out.println("Total Dice Rolls: " + diceRollCount);
    }
}
