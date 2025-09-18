package dev.sharathk;

import java.util.*;

public class WarGame {
    private Player player1;
    private Player player2;
    private Scanner scanner;
    private int roundCount;
    private static final int MAX_ROUND_LIMIT = 1000;

    public WarGame(String player1Name, String player2Name) {
        this.player1 = new Player(player1Name);
        this.player2 = new Player(player2Name);
        this.scanner = new Scanner(System.in);
        this.roundCount = 0;
    }

    public void startGame() {
        System.out.println(this.player1.getName() + " vs " + this.player2.getName());
        dealCards();
        playGame();
    }

    public void dealCards() {
        Deck deck = new Deck();
        System.out.println(deck);
        while(!deck.isEmpty()) {
            Card card1 = deck.dealCard();
            Card card2 = deck.dealCard();

            if(card1 != null) player1.addCard(card1);
            if(card2 != null) player2.addCard(card2);
        }
        System.out.println("Cards dealt!");
        System.out.println("Player 1: " + player1.getName() + " has " + player1.getHandSize() + " cards.");
        System.out.println("Player 2: " + player2.getName() + " has " + player2.getHandSize() + " cards.");
        System.out.print("\nPress Enter to start the game...");
        scanner.nextLine();
    }

    public void playGame() {
        while(player1.hasCards() && player2.hasCards() && roundCount < MAX_ROUND_LIMIT) {
            roundCount++;
            System.out.println("\n--- Round " + roundCount + " ---");
            System.out.println(player1.getName() + ": " + player1.getHandSize() + " cards | " +
                    player2.getName() + ": " + player2.getHandSize() + " cards");

            List<Card> cardsInPlay = new ArrayList<>();
            Card card1 = player1.playCard();
            Card card2 = player2.playCard();

            System.out.println(player1.getName() + " plays: " + card1);
            System.out.println(player2.getName() + " plays: " + card2);
            cardsInPlay.addAll(List.of(card1, card2));

            int compareResult = compareCards(card1, card2);

            if (compareResult > 0) {
                System.out.println(player1.getName() + " wins the round!");
                player1.addCards(cardsInPlay);
            } else if (compareResult < 0) {
                System.out.println(player2.getName() + " wins the round!");
                player2.addCards(cardsInPlay);
            } else {
                System.out.println("WAR! Cards are equal!");
                Optional<List<Card>> warResult = handleWar(cardsInPlay);
            }

            if (roundCount % 10 == 0) {
                System.out.println("Press Enter to continue...");
                scanner.nextLine();
            }
        }
        announceWinner();
    }

    public Optional<List<Card>> handleWar(List<Card> cardsInPlay) {
        System.out.println("--- WAR BEGINS ---");
        while(true) {
            if (player1.getHandSize() < 4) {
                System.out.println(player1.getName() + " doesn't have enough cards for war!");
                player2.addCards(cardsInPlay);
                return Optional.empty();
            }
            if (player2.getHandSize() < 4) {
                System.out.println(player2.getName() + " doesn't have enough cards for war!");
                player1.addCards(cardsInPlay);
                return Optional.empty();
            }

            for (int i  = 0; i < 3 ; i++) {
                cardsInPlay.add(player1.playCard());
                cardsInPlay.add(player2.playCard());
            }
            System.out.println("Each player puts 3 card face down...");

            Card faceUpCard1 = player1.playCard();
            Card faceUpCard2 = player2.playCard();

            cardsInPlay.addAll(List.of(faceUpCard1, faceUpCard2));
            int compareResult = compareCards(faceUpCard1, faceUpCard2);
            if (compareResult > 0) {
                System.out.println(player1.getName() + " wins the war and gets " + cardsInPlay.size() + " cards!");
                player1.addCards(cardsInPlay);
                return Optional.of(cardsInPlay);
            } else if (compareResult < 0) {
                System.out.println(player2.getName() + " wins the war and gets " + cardsInPlay.size() + " cards!");
                player2.addCards(cardsInPlay);
                return Optional.of(cardsInPlay);
            } else {
                System.out.println("--- WAR CONT ---");
            }
        }
    }

    private int compareCards(Card card1, Card card2) {
        return Integer.compare(card1.getRank().getValue(), card2.getRank().getValue());
    }

    private void announceWinner() {
        System.out.println("\n=================================");
        System.out.println("           GAME OVER!            ");
        System.out.println("=================================");
        System.out.println("Total rounds played: " + roundCount);
        if (player1.hasCards()) {
            System.out.println(player1.getName() + " WINS!");
        } else if (player2.hasCards()) {
            System.out.println(player2.getName() + " WINS!");
        } else {
            System.out.println("Game ended after " + MAX_ROUND_LIMIT + " rounds!");
            if (player1.getHandSize() > player2.getHandSize()) {
                System.out.println(player1.getName() + " WINS with " + player1.getHandSize() + " cards!");
            } else if (player2.getHandSize() > player1.getHandSize()) {
                System.out.println(player2.getName() + " WINS with " + player2.getHandSize() + " cards!");
            } else {
                System.out.println("It's a TIE!");
            }
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("=================================");
        System.out.println("    Welcome to WAR Card Game!    ");
        System.out.println("=================================");
        System.out.print("Enter Player 1 name: ");
        String player1Name = input.nextLine().trim();
        System.out.print("Enter Player 2 name: ");
        String player2Name = input.nextLine().trim();

        WarGame game = new WarGame(player1Name.isEmpty() ? nameGenerator() : player1Name, player2Name.isEmpty() ? nameGenerator() : player2Name);
        game.startGame();
    }

    private static String nameGenerator() {
        List<String> names = List.of("Blade", "Storm", "Ember", "Frost", "Thunder", "Shadow", "Phoenix", "Dragon", "Wolf");
        Random randomGen = new Random();
        return names.get(randomGen.nextInt(names.size()));
    }
}