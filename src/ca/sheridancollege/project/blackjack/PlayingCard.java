/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project.blackjack;
import ca.sheridancollege.project.*;
import static ca.sheridancollege.project.blackjack.Value.ACE;


/**
 *
 * @author rahik
 */
public class PlayingCard extends Card {
       
    private Value value;
    private Suit suit;
    private int v;
    
    public PlayingCard(Value value, Suit suit) {
        this.suit = suit;
        this.value = value;
        this.v = setInitV(this.value);
    }
    
    private int setInitV(Value value) {
        switch (value) {
            case TWO:
                return 2;
            case THREE:
                return 3;
            case FOUR:
                return 4;
            case FIVE:
                return 5;
            case SIX:
                return 6;
            case SEVEN:
                return 7;
            case EIGHT:
                return 8;
            case NINE:
                return 9;
            case TEN:
            case JACK:
            case QUEEN:
            case KING:
                return 10;
            case ACE:
                return 11;
            default:
                return 0;
        }
    }
    
    public void setV(int v) {
        this.v = v;
    }
    
    public int getV() {
        return this.v;
    }
    
    public Value getValue() {
        return this.value;
    }
    
    public Suit getSuit() {
        return this.suit;
    }
    
    @Override
    public String toString () {
        return this.value + " of " + this.suit;
    }
}
