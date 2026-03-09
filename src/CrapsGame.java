import java.util.Random;
import java.util.Scanner;

public class CrapsGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rnd = new Random();
        String gameState;

        do
        {
            int die1 = rnd.nextInt(6) + 1;
            int die2 = rnd.nextInt(6) + 1;

            int sum = die1 + die2;

            System.out.println("First roll!!");
            System.out.println("Die 1: " + die1);
            System.out.println("Die 2: " + die2);
            System.out.println("Sum: " + sum);

            if (sum == 2 || sum == 3 || sum == 12)
            {
                System.out.println("Craps! Game over, You loss!");
            }
            else if (sum == 7 || sum == 11)
            {
                System.out.println("Natural! You won!");
            }
            else
            {
                int point = sum;
                System.out.println("\nThe point is: " + point);

                boolean rollAgain = true;

                while (rollAgain)
                {
                    die1 = rnd.nextInt(6) + 1;
                    die2 = rnd.nextInt(6) + 1;

                    sum = die1 + die2;

                    System.out.println("\nRolling again!!");
                    System.out.println("Die 1: " + die1);
                    System.out.println("Die 2: " + die2);
                    System.out.println("Sum: " + sum);

                    if (sum == point)
                    {
                        System.out.println("Made point and won.");
                        rollAgain = false;
                    }
                    else if (sum == 7)
                    {
                        System.out.println("Got a seven and lost");
                        rollAgain = false;
                    }
                    else
                    {
                        System.out.println("Trying for point!");
                    }
                }
            }

            do {
                System.out.print("\nDo you want to play again? (y/n): ");
                gameState = scanner.nextLine();
                if (!gameState.equalsIgnoreCase("y") && !gameState.equalsIgnoreCase("n"))
                {
                    System.out.println("Invalid input. Please enter y or n.");
                }

            } while (!gameState.equalsIgnoreCase("y") && !gameState.equalsIgnoreCase("n"));

        } while (gameState.equalsIgnoreCase("y"));
    }
}
