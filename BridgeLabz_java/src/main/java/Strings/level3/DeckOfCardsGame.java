package main.java.JavaStrings.Level3;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: DeckOfCardsGame
 *
 * Explanation:
 * Initializes a 52-card deck, shuffles it with Fisher-Yates using
 * Math.random(), distributes cards evenly to players in a 2D array, prints
 * each player's hand, and closes Scanner.
 */
import java.util.Scanner;

public class DeckOfCardsGame {
    private static final String[] SUITS = {"Hearts", "Diamonds", "Clubs", "Spades"};
    private static final String[] RANKS = {
            "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King", "Ace"
    };

    // Initialize deck as "rank of suit"
    public static String[] initializeDeck() {
        int numOfCards = SUITS.length * RANKS.length;
        String[] deck = new String[numOfCards];
        int index = 0;
        for (String suit : SUITS) {
            for (String rank : RANKS) {
                deck[index++] = rank + " of " + suit;
            }
        }
        return deck;
    }

    // Shuffle deck using the specified remaining-range swap logic
    public static String[] shuffleDeck(String[] deck) {
        int n = deck.length;
        for (int i = 0; i < n; i++) {
            int randomCardNumber = i + (int) (Math.random() * (n - i));
            String temp = deck[i];
            deck[i] = deck[randomCardNumber];
            deck[randomCardNumber] = temp;
        }
        return deck;
    }

    // Distribute n cards among x players into a 2D array [players][cardsPerPlayer]
    public static String[][] distributeCards(String[] deck, int players) {
        int n = deck.length;
        if (players <= 0 || n % players != 0) {
            return null;
        }

        int cardsPerPlayer = n / players;
        String[][] hands = new String[players][cardsPerPlayer];
        int cardIndex = 0;

        for (int c = 0; c < cardsPerPlayer; c++) {
            for (int p = 0; p < players; p++) {
                hands[p][c] = deck[cardIndex++];
            }
        }
        return hands;
    }

    // Print each player's distributed cards
    public static void printPlayerCards(String[][] hands) {
        for (int p = 0; p < hands.length; p++) {
            System.out.print("Player " + (p + 1) + ": ");
            for (int c = 0; c < hands[p].length; c++) {
                System.out.print(hands[p][c] + (c + 1 < hands[p].length ? ", " : ""));
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read number of players
        System.out.print("Enter number of players: ");
        int players = input.nextInt();

        String[] deck = initializeDeck();
        deck = shuffleDeck(deck);

        String[][] hands = distributeCards(deck, players);
        if (hands == null) {
            System.out.println("Cannot evenly distribute " + deck.length + " cards among " + players + " players.");
        } else {
            printPlayerCards(hands);
        }

        // Close Scanner to release input stream
        input.close();
    }
}
