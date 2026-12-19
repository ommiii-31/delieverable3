package ca.sheridancollege.project;
public class Dealer extends Player {
    private Hand hand = new Hand();
    public Dealer() { super("Dealer"); }
    public Hand getHand() { return hand; }
    public boolean shouldHit() { return hand.getHandValue() < 17; }
    @Override public void play() { /* BlackjackGame deals cards for the dealer automatically. */ }
}
