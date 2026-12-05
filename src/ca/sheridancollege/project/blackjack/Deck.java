/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project.blackjack;
import ca.sheridancollege.project.*;

/**
 *
 * @author Rahika Faruque Dec 2026
 */
public class Deck extends GroupOfCards {
    private static Deck object = null;
    
    private Deck(){
        super(52); //52 cards in a standard deck, this remains despite any .remove() usage
        for (int i = 0; i < Suit.values().length; i++) {
            for (int j = 0; j < Value.values().length; j++) {
                getCards().add(new PlayingCard(Value.values()[j], Suit.values()[i]));
            }
        }
        shuffle();
    }
    
    public static Deck getInstance()
    {
        if (object == null)
        {
            object = new Deck();
        }
        return object;
    }
    
 
}
