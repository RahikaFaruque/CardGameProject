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
    
    public BlackjackPlayer(String name, Hand hand) {
        super(name);
        this.hand = hand;
    }
    
    private void hit(PlayingCard card) {
        hand.addCard(card);
    }
    
    @Override
    public void play() {
        
    }
}
