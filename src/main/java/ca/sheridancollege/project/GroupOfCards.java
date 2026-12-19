package ca.sheridancollege.project;
import java.util.ArrayList;
import java.util.Collections;
// Adapted from the supplied base class, with an initialized card list.
public class GroupOfCards {
    private ArrayList<Card> cards = new ArrayList<Card>();
    private int size;
    public GroupOfCards(int size) { this.size = size; }
    public ArrayList<Card> getCards() { return cards; }
    public void shuffle() { Collections.shuffle(cards); }
    public int getSize() { return size; }
    public void setSize(int size) { this.size = size; }
}
