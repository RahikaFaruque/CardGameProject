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
public class Deck extends GroupOfCards {
    private ArrayList<PlayingCard> deck = new ArrayList<PlayingCard>();
    private static Deck object = null;
    
    private Deck(){
        for (int i = 0; i < Suit.values().length; i++) {
            for (int j = 0; j < Value.values().length; j++) {
                deck.add(new PlayingCard(Value.values()[j], Suit.values()[i]));
            }
        }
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
