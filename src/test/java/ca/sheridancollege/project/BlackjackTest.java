package ca.sheridancollege.project;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class BlackjackTest {
    // Good: a standard hand is added correctly.
    @Test public void testHandValueGood() {
        Hand hand = new Hand(); hand.addCard(new PlayingCard("10", "Hearts"));
        hand.addCard(new PlayingCard("7", "Clubs"));
        assertEquals(17, hand.getHandValue());
    }
    // Boundary: 21 is not bust.
    @Test public void testHandValueBoundary() {
        Hand hand = new Hand(); hand.addCard(new PlayingCard("Ace", "Hearts"));
        hand.addCard(new PlayingCard("King", "Clubs"));
        assertEquals(21, hand.getHandValue());
    }
    // Bad: total over 21 is bust.
    @Test public void testHandValueBad() {
        Hand hand = new Hand(); hand.addCard(new PlayingCard("King", "Clubs"));
        hand.addCard(new PlayingCard("Queen", "Clubs"));
        hand.addCard(new PlayingCard("2", "Clubs"));
        assertTrue(hand.isBust());
    }
    // Boundary: an Ace must switch from 11 down to 1.
    @Test public void testAceBoundary() {
        Hand hand = new Hand(); hand.addCard(new PlayingCard("Ace", "Hearts"));
        hand.addCard(new PlayingCard("9", "Clubs")); hand.addCard(new PlayingCard("5", "Spades"));
        assertEquals(15, hand.getHandValue());
    }
    // Good: a new deck has 52 cards.
    @Test public void testDeckGood() { assertEquals(52, new Deck().getCards().size()); }
    // Boundary: after 52 cards are removed, none remain.
    @Test public void testDeckBoundary() {
        Deck deck = new Deck(); for (int i = 0; i < 52; i++) { deck.dealCard(); }
        assertEquals(0, deck.getCards().size());
    }
    // Bad: dealing from an empty deck is handled without crashing.
    @Test public void testDeckBad() {
        Deck deck = new Deck(); for (int i = 0; i < 52; i++) { deck.dealCard(); }
        assertEquals(null, deck.dealCard());
    }
    // Good: starting hands each have two cards.
    @Test public void testStartGameGood() {
        BlackjackGame game = new BlackjackGame("Blackjack"); game.setupGame("Sam");
        assertEquals(2, game.getBlackjackPlayer().getHand().getCards().size());
    }
    // Good: hit adds one card.
    @Test public void testHitGood() {
        BlackjackGame game = new BlackjackGame("Blackjack"); game.setupGame("Sam");
        game.getBlackjackPlayer().getHand().clear();
        assertTrue(game.hitPlayer()); assertEquals(1, game.getBlackjackPlayer().getHand().getCards().size());
    }
    // Bad: hit is rejected once player has 21.
    @Test public void testHitBad() {
        BlackjackGame game = new BlackjackGame("Blackjack"); game.setupGame("Sam");
        game.getBlackjackPlayer().getHand().clear();
        game.getBlackjackPlayer().takeCard(new PlayingCard("Ace", "Clubs"));
        game.getBlackjackPlayer().takeCard(new PlayingCard("King", "Clubs"));
        assertFalse(game.hitPlayer());
    }
    // Boundary: dealer holds at exactly 17.
    @Test public void testDealerBoundary() {
        Dealer dealer = new Dealer(); dealer.getHand().addCard(new PlayingCard("10", "Hearts"));
        dealer.getHand().addCard(new PlayingCard("7", "Clubs"));
        assertFalse(dealer.shouldHit());
    }
    // Good: dealer draws when below 17.
    @Test public void testDealerGood() {
        Dealer dealer = new Dealer(); dealer.getHand().addCard(new PlayingCard("10", "Hearts"));
        dealer.getHand().addCard(new PlayingCard("6", "Clubs"));
        assertTrue(dealer.shouldHit());
    }
    // Good: player with 20 beats dealer with 18.
    @Test public void testWinnerGood() {
        BlackjackGame game = new BlackjackGame("Blackjack"); game.setupGame("Sam");
        game.getBlackjackPlayer().getHand().clear(); game.getDealer().getHand().clear();
        game.getBlackjackPlayer().takeCard(new PlayingCard("King", "Hearts"));
        game.getBlackjackPlayer().takeCard(new PlayingCard("Queen", "Hearts"));
        game.getDealer().getHand().addCard(new PlayingCard("10", "Clubs"));
        game.getDealer().getHand().addCard(new PlayingCard("8", "Clubs"));
        assertEquals("Win", game.getResult());
    }
    // Boundary: equal values mean tie.
    @Test public void testWinnerBoundary() {
        BlackjackGame game = new BlackjackGame("Blackjack"); game.setupGame("Sam");
        game.getBlackjackPlayer().getHand().clear(); game.getDealer().getHand().clear();
        game.getBlackjackPlayer().takeCard(new PlayingCard("10", "Hearts"));
        game.getDealer().getHand().addCard(new PlayingCard("10", "Clubs"));
        assertEquals("Tie", game.getResult());
    }
    // Bad: player busted, loses.
    @Test public void testWinnerBad() {
        BlackjackGame game = new BlackjackGame("Blackjack"); game.setupGame("Sam");
        game.getBlackjackPlayer().getHand().clear();
        game.getBlackjackPlayer().takeCard(new PlayingCard("King", "Hearts"));
        game.getBlackjackPlayer().takeCard(new PlayingCard("Queen", "Spades"));
        game.getBlackjackPlayer().takeCard(new PlayingCard("2", "Clubs"));
        assertEquals("Lose", game.getResult());
    }
}
