import java.util.Random;
import java.util.Scanner;
public class DieRoller
{


    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        String again;

        do {
            System.out.println();
            System.out.printf("%-8s%-8s%-8s%-8s%-8s%n", "Roll", "Die1", "Die2", "Die3", "Sum");
            System.out.println("----------------------------------------------------------");

            int rollNumber = 0;
            boolean triple = false;

            // Keep throwing until all three dice match
            while (!triple) {
                rollNumber++;
                int die1 = random.nextInt(6) + 1;
                int die2 = random.nextInt(6) + 1;
                int die3 = random.nextInt(6) + 1;
                int sum = die1 + die2 + die3;

                System.out.printf("%-8d%-8d%-8d%-8d%-8d%n", rollNumber, die1, die2, die3, sum);

                triple = (die1 == die2 && die2 == die3);
            }

            System.out.println("\nTriple! It took " + rollNumber + " rolls.");
            System.out.print("Play again? (y/n): ");
            again = scanner.nextLine().trim();

        } while (again.equalsIgnoreCase("y"));

        System.out.println("Thanks for playing!");
        scanner.close();
    }
}