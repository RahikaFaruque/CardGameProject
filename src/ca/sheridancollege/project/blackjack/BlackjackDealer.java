/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project.blackjack;

/**
 *
 * @author rahik
 */
public class BlackjackDealer extends BlackjackPlayer {
    
    public BlackjackDealer(Hand hand) {
        super("Dealer", hand);
    }
    
    public PlayingCard dealCard(Deck deck) {
        return (PlayingCard) deck.getCards().remove(0);
    }
    
    @Override
    public void play ()
    {
        updateStatus();
        
        if (status == PlayerStatus.ACTIVE && hand.getTotal() >= 17) {
            status = PlayerStatus.STANDING;
        }
    }
    
    public void play(Deck deck) {

        updateStatus();

        while (status == PlayerStatus.ACTIVE) {

            if (hand.getTotal() >= 17) {

                status = PlayerStatus.STANDING;
                System.out.println("Dealer stands.");
                break;
            }

            PlayingCard card = dealCard(deck);

            hit(card);

            System.out.println("Dealer hits and receives: " + card);

            System.out.println("Dealer total: " + hand.getTotal());
        }
    }
}
