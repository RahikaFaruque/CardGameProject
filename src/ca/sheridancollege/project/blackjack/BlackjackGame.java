/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project.blackjack;
import ca.sheridancollege.project.*;

/**
 *
 * @author rahik
 */
public class BlackjackGame extends Game {
    
    private Deck deck;
    private BlackjackPlayer player;
    private BlackjackDealer dealer;
    
    
    public BlackjackGame(BlackjackPlayer player, BlackjackDealer dealer) {
        super("Blackjack");
        this.player = player;
        this.dealer = dealer;
        this.deck = Deck.getInstance();
        
        getPlayers().add(player);
        getPlayers().add(dealer);
    }
    
    public Deck getDeck() {
        return deck;
    }
    
    public void dealInitialCards() {
        player.hit(dealer.dealCard(deck));
        dealer.hit(dealer.dealCard(deck));
        player.hit(dealer.dealCard(deck));
        dealer.hit(dealer.dealCard(deck));
    }
    
    @Override
    public void play() {
        dealInitialCards();
    }
    
    @Override
    public void declareWinner() {
        System.out.println("Game Over");
        
        if (player.getStatus() == PlayerStatus.BUST) {
            System.out.println("Dealer wins.");
        } else if (dealer.getStatus() == PlayerStatus.BUST) {
            System.out.println("Player wins.");
        } else if (player.hand.getTotal() > dealer.hand.getTotal()) {
            System.out.println("Player wins");
        } else if (dealer.hand.getTotal() > player.hand.getTotal()) {
            System.out.println("Dealer wins.");
        } else {
            System.out.println("It's a tie.");
        }
    }
}
