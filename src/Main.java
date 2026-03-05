import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        welcomeMessage();
        gameEngine();
    }
    public static void welcomeMessage() {
        System.out.println("Welcome to Rock, Paper, Scissors Game!");
    }
    public static void gameEngine() {
        boolean continues;

        do {
            System.out.println("Enter number 1-3 to choose your choice!");
            System.out.println("[1]= Rock [2]= Paper [3]= Scissors");

            int playerChoice = getPlayerChoice();
            int computerChoice = getComputerChoice();

            if (playerChoice == computerChoice) {
                System.out.println("Draw!");
            } else if (playerChoice == 2 && computerChoice == 1) {
                System.out.println("You have win!");
            } else if (playerChoice == 3 && computerChoice == 2) {
                System.out.println("You have win!");
            } else {
                System.out.println("You have lose. Computer wins!");
            }

            continues = gameRestart();
        } while (continues);
    }
    public static boolean gameRestart() {
        Scanner gsc = new Scanner(System.in);

        System.out.println("Want to play again? (y/n)");
        return !gsc.nextLine().toLowerCase(Locale.ROOT).equals("n");
    }
    public static int getPlayerChoice() {
        boolean loop = true;
        int playerChoice;

        do {
            playerChoice = sc.nextInt();

            if (playerChoice > 3) {
                System.out.println("Invalid Number. Type numbers 1-3!");
            } else {
                loop = false;
            }
        }while (loop);
        return playerChoice;
    }
    public static int getComputerChoice() {
        Random random = new Random();

        int index = random.nextInt(3);

        return index +1;
    }
}