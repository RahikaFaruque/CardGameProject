/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project.blackjack;
import ca.sheridancollege.project.*;
import java.util.ArrayList;

/**
 *
 * @author rahik
 */
public class Hand extends GroupOfCards {
    private ArrayList<PlayingCard> hand = new ArrayList<PlayingCard>();
    private int total = 0;
    private boolean hasAceEqOne = false;
    
    public void addCard(PlayingCard card) {
        hand.add(card);
        if (total > 21 && !hasAceEqOne)
        {
            card.setV(1);
            hasAceEqOne = true;
        }
    }
    
    public void calcHand() {
        for (PlayingCard c : hand)
        {
            total = total + c.getV();
        }
    }
}
