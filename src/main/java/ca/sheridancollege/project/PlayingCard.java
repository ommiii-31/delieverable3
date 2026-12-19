package ca.sheridancollege.project;
public class PlayingCard extends Card {
    private String rank;
    private String suit;
    public PlayingCard(String rank, String suit) { this.rank = rank; this.suit = suit; }
    public String getRank() { return rank; }
    public String getSuit() { return suit; }
    public int getValue() {
        if (rank.equals("Ace")) { return 11; }
        if (rank.equals("Jack") || rank.equals("Queen") || rank.equals("King")) { return 10; }
        return Integer.parseInt(rank);
    }
    @Override public String toString() { return rank + " of " + suit; }
}
