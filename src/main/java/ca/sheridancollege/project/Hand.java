package ca.sheridancollege.project;
import java.util.ArrayList;
public class Hand {
    private ArrayList<PlayingCard> cards = new ArrayList<PlayingCard>();
    public void addCard(PlayingCard card) { if (card != null) { cards.add(card); } }
    public ArrayList<PlayingCard> getCards() { return cards; }
    public int getHandValue() {
        int total = 0; int aces = 0;
        for (PlayingCard card : cards) {
            total = total + card.getValue();
            if (card.getRank().equals("Ace")) { aces++; }
        }
        while (total > 21 && aces > 0) { total = total - 10; aces--; }
        return total;
    }
    public boolean isBust() { return getHandValue() > 21; }
    public void clear() { cards.clear(); }
    @Override public String toString() { return cards.toString(); }
}
