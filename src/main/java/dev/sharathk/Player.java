package dev.sharathk;

import java.util.*;

public class Player {
    private String name;
    private Queue<Card> hand;

    public Player(String name) {
        this.name = name;
        this.hand = new LinkedList<>();
    }

    public String getName() {
        return name;
    }

    public Card playCard() {
        return hand.poll();
    }

    public void addCard(Card card) {
        hand.add(card);
    }

    public void addCards(List<Card> cards) {
        Collections.shuffle(cards);
        hand.addAll(cards);
    }

    public int getHandSize() {
        return hand.size();
    }

    public boolean hasCards() {
        return !hand.isEmpty();
    }
}
