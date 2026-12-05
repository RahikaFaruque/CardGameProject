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
    
    private void calcHand() {
        total = 0; //reset each time it's called before the loop executes
        for (Card c : getCards())
        {
            PlayingCard blackjackCard = (PlayingCard) c;
            total = total + blackjackCard.getV();
        }
        
        for (Card c : getCards())
        {
            PlayingCard blackjackCard = (PlayingCard) c;
            if (total > 21 && blackjackCard.getValue() == Value.ACE && blackjackCard.getV() == 11) {
                // if the hand is a bust and looping through the hand reaches an ACE that isn't already given a numerical value of 1
                blackjackCard.setV(1); // set the numerical value to 1
                total = total - 10; // subtract 10 from the total to reflect the change 11 -> 1
            }
        }
    }
    
    public int getTotal() {
        calcHand();
        return total;
    }
    
    public void addCard(PlayingCard card) {
        getCards().add(card);
        calcHand(); // immediately check if any ACEs need to be set to 1
    }
}
