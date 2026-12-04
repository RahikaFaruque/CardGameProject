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
public class Hand extends GroupOfCards {
    private int total = 0;
    
    public Hand() {
        super(11); // the theoretical maximum number of cards in a blackjack hand
        // int size exists as a property in the given starter code for GroupOfCards
    }
    
    public void calcHand() {
        for (Card c : getCards())
        {
            PlayingCard blackjackCard = (PlayingCard) c;
            total = total + blackjackCard.getV();
        }
    }
    
    
}
