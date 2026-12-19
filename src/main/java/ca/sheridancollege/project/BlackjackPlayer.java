package ca.sheridancollege.project;
public class BlackjackPlayer extends Player {
    private Hand hand = new Hand();
    public BlackjackPlayer(String name) { super(name); }
    public Hand getHand() { return hand; }
    public void takeCard(PlayingCard card) { hand.addCard(card); }
    public int getHandValue() { return hand.getHandValue(); }
    @Override public void play() { /* Choices are handled by BlackjackGame's console interface. */ }
}
