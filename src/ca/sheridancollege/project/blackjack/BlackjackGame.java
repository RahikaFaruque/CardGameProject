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
public class BlackjackGame extends Game {
    
    private Deck deck;
    private BlackjackPlayer player;
    private BlackjackDealer dealer;
    
    
    public BlackjackGame(BlackjackPlayer player, BlackjackDealer dealer) {
        super("Blackjack");
        this.player = player;
        this.dealer = dealer;
        
        getPlayers().add(player);
        getPlayers().add(dealer);
    }
    
    public void play() {
        
    }
    
    public void declareWinner() {
        
    }
}
