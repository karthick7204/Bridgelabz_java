package main.java.JavaStrings.Level2;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: RockPaperScissorsGame
 *
 * Explanation:
 * Plays multiple rounds of Rock-Paper-Scissors between a user and the
 * computer, computes win averages and percentages in a 2D String array, and
 * displays per-game results and overall stats in tabular format.
 */
import java.util.Scanner;

public class RockPaperScissorsGame {
    // Computer choice using Math.random()
    public static String getComputerChoice() {
        int pick = (int) (Math.random() * 3);
        if (pick == 0) return "rock";
        if (pick == 1) return "paper";
        return "scissors";
    }

    // Determine winner: "User", "Computer", or "Draw"
    public static String findWinner(String userChoice, String computerChoice) {
        String u = userChoice.toLowerCase();
        String c = computerChoice.toLowerCase();

        if (u.equals(c)) {
            return "Draw";
        }
        if ((u.equals("rock") && c.equals("scissors"))
                || (u.equals("paper") && c.equals("rock"))
                || (u.equals("scissors") && c.equals("paper"))) {
            return "User";
        }
        return "Computer";
    }

    // Calculate average and percentage wins in a 2D String array
    public static String[][] calculateStats(int userWins, int computerWins, int totalGames) {
        double userAvg = (double) userWins / totalGames;
        double compAvg = (double) computerWins / totalGames;
        double userPct = (userWins * 100.0) / totalGames;
        double compPct = (computerWins * 100.0) / totalGames;

        return new String[][]{
                {"User", String.valueOf(userWins), String.format("%.2f", userAvg), String.format("%.2f%%", userPct)},
                {"Computer", String.valueOf(computerWins), String.format("%.2f", compAvg), String.format("%.2f%%", compPct)}
        };
    }

    // Display game-by-game results and summary stats table
    public static void displayResults(String[][] gameHistory, String[][] stats) {
        System.out.println("\nGame\tUser\t\tComputer\tWinner");
        System.out.println("------------------------------------------------");
        for (int i = 0; i < gameHistory.length; i++) {
            System.out.printf("%d\t%-12s\t%-12s\t%s%n",
                    (i + 1), gameHistory[i][0], gameHistory[i][1], gameHistory[i][2]);
        }

        System.out.println("\nPlayer\t\tWins\tAverage\t\tWin %");
        System.out.println("------------------------------------------------");
        for (String[] row : stats) {
            System.out.printf("%-12s\t%s\t%s\t\t%s%n", row[0], row[1], row[2], row[3]);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read total games to play
        System.out.print("Enter number of games: ");
        int games = input.nextInt();

        if (games <= 0) {
            System.out.println("Number of games must be positive.");
            input.close();
            return;
        }

        String[][] history = new String[games][3];
        int userWins = 0;
        int computerWins = 0;

        // Play each round
        for (int i = 0; i < games; i++) {
            System.out.print("Game " + (i + 1) + " - Enter choice (rock/paper/scissors): ");
            String userChoice = input.next().toLowerCase();
            String computerChoice = getComputerChoice();
            String winner = findWinner(userChoice, computerChoice);

            history[i][0] = userChoice;
            history[i][1] = computerChoice;
            history[i][2] = winner;

            if ("User".equals(winner)) {
                userWins++;
            } else if ("Computer".equals(winner)) {
                computerWins++;
            }
        }

        String[][] stats = calculateStats(userWins, computerWins, games);
        displayResults(history, stats);

        // Close Scanner to release input stream
        input.close();
    }
}
