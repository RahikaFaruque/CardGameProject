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
public class BlackjackPlayer extends Player {
    protected Hand hand;
    protected PlayerStatus status;
    
    public BlackjackPlayer(String name, Hand hand) {
        super(name);
        this.hand = hand;
        this.status = PlayerStatus.ACTIVE;
    }
    
    public Hand getHand() {
        return this.hand;
    }
    
    public PlayerStatus getStatus() {
        return this.status;
    }
    
    private void updateStatus() {
        if (hand.getTotal() > 21) {
            status = PlayerStatus.BUST;
        }
        else if (hand.getTotal() == 21 ) {
            status = PlayerStatus.BLACKJACK;
        }
        else {
            status = PlayerStatus.ACTIVE;
        }
    }
    
    public void hit(PlayingCard card) {
        hand.addCard(card);
        updateStatus();
    }
    
    @Override
    public void play() {
        
    }
}
