public class SnakeLadder {

    public static void main(String[] args) {

        System.out.println("Welcome to Snake and Ladder Game");

        // UC1: Starting Position
        int position = 0;

        // UC4: Repeat until position reaches 100
        while (position < 100) {

            System.out.println("\nCurrent Position: " + position);

            // UC2: Roll the Die
            int dice = (int) (Math.random() * 6) + 1;

            System.out.println("Dice Rolled: " + dice);

            // UC3: Generate Option
            int option = (int) (Math.random() * 3);

            switch (option) {

                case 0:
                    System.out.println("Option: No Play");
                    break;

                case 1:
                    System.out.println("Option: Ladder");
                    position = position + dice;
                    break;

                case 2:
                    System.out.println("Option: Snake");
                    position = position - dice;
                    break;
            }

            // Restart if position becomes negative
            if (position < 0) {
                position = 0;
            }

            System.out.println("New Position: " + position);
        }

        System.out.println("\nPlayer Reached Position 100!");
        System.out.println("Game Over");
    }
}