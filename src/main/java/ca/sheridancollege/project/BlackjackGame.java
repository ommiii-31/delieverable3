package ca.sheridancollege.project;
import java.util.Scanner;
public class BlackjackGame extends Game {
    private Deck deck;
    private Dealer dealer;
    private BlackjackPlayer player;
    public BlackjackGame(String name) { super(name); }
    public void setupGame(String playerName) {
        deck = new Deck(); dealer = new Dealer(); player = new BlackjackPlayer(playerName);
        getPlayers().clear(); getPlayers().add(player); getPlayers().add(dealer);
        for (int i = 0; i < 2; i++) {
            player.takeCard(deck.dealCard()); dealer.getHand().addCard(deck.dealCard());
        }
    }
    public BlackjackPlayer getBlackjackPlayer() { return player; }
    public Dealer getDealer() { return dealer; }
    public Deck getDeck() { return deck; }
    public boolean hitPlayer() {
        if (player == null || player.getHandValue() >= 21) { return false; }
        PlayingCard card = deck.dealCard();
        if (card == null) { return false; }
        player.takeCard(card); return true;
    }
    public void dealerTurn() {
        while (!player.getHand().isBust() && dealer.shouldHit()) {
            PlayingCard card = deck.dealCard();
            if (card == null) { break; }
            dealer.getHand().addCard(card);
        }
    }
    public String getResult() {
        int p = player.getHandValue(); int d = dealer.getHand().getHandValue();
        if (p > 21) { return "Lose"; }
        if (d > 21) { return "Win"; }
        if (p > d) { return "Win"; }
        if (p < d) { return "Lose"; }
        return "Tie";
    }
    @Override public void declareWinner() { System.out.println("Result: " + getResult()); }
    @Override public void play() {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Blackjack! Enter your name:");
        String playerName = input.nextLine().trim();
        if (playerName.length() == 0) { playerName = "Player"; }
        setupGame(playerName);
        System.out.println("Dealer shows: " + dealer.getHand().getCards().get(0));
        while (player.getHandValue() < 21) {
            System.out.println(player.getName() + " has " + player.getHand() + " (" + player.getHandValue() + ")");
            System.out.println("Type H to Hit or S to Stand:");
            String choice = input.nextLine().trim();
            if (choice.equalsIgnoreCase("S")) { break; }
            if (choice.equalsIgnoreCase("H")) {
                if (!hitPlayer()) { System.out.println("No more cards available."); break; }
            } else { System.out.println("Please enter H or S."); }
        }
        if (player.getHand().isBust()) { System.out.println("Player busts!"); }
        else { dealerTurn(); }
        System.out.println("Player: " + player.getHand() + " (" + player.getHandValue() + ")");
        System.out.println("Dealer: " + dealer.getHand() + " (" + dealer.getHand().getHandValue() + ")");
        declareWinner();
    }
    public static void main(String[] args) { new BlackjackGame("Blackjack").play(); }
}
