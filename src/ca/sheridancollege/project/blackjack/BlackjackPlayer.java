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
    private Action action;
    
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
    
    protected void updateStatus() {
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
    
    public void setAction(Action action) {
        this.action = action;
    }
    
    @Override
    public void play() {
        if (this.action == Action.HIT) {
            this.status = PlayerStatus.ACTIVE;
        }
        else if (this.action == Action.STAND) {
            this.status = PlayerStatus.STANDING;
        }
    }
}
