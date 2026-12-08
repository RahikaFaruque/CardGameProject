/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project.blackjack;
import ca.sheridancollege.project.*;
import java.util.Scanner;
/**
 *
 * @author rahik
 * @author gursimrat
 */
public class BlackjackGame extends Game {
    
    private Deck deck;
    private BlackjackPlayer player;
    private BlackjackDealer dealer;
    private Scanner scanner;
    
    public BlackjackGame(BlackjackPlayer player, BlackjackDealer dealer,Scanner scanner) {
        super("Blackjack");
        this.player = player;
        this.dealer = dealer;
        this.scanner = scanner;
        this.deck = Deck.getInstance();
        
        getPlayers().add(player);
        getPlayers().add(dealer);
    }
    
    public Deck getDeck() {
        return deck;
    }
    
    public void dealInitialCards() {
        player.hit(dealer.dealCard(deck));
        dealer.hit(dealer.dealCard(deck));
        player.hit(dealer.dealCard(deck));
        dealer.hit(dealer.dealCard(deck));
    }
    
    @Override
    public void play() {
        System.out.println("Welcome to Blackjack!");
        dealInitialCards();
        System.out.println("Cards are dealt!");
        
        System.out.println("\n--- " + player.getName() + "'s Hand ---");
        
        System.out.println(player.getHand().getCards().get(0));
        System.out.println(player.getHand().getCards().get(1));

        System.out.println("Player Total: " + player.getHand().getTotal());
        
        System.out.println("\n--- Dealer's Hand ---");

        System.out.println(dealer.getHand().getCards().get(0));
        System.out.println("[Hidden Card]");

        //System.out.println("Dealer Total: " + dealer.getHand().getTotal());

  
        
        int playerTotal = player.getHand().getTotal();
        
        //Player gets 21
        if (playerTotal == 21) {

            System.out.println("Blackjack!");

            declareWinner();
            return;
        }

        //Player busts
        if (playerTotal > 21) {

            declareWinner();
            return;
        }   
        
        while (player.getStatus() == PlayerStatus.ACTIVE) {
            
            System.out.println("\n--- Your Turn ---");
            System.out.println("Your total: "
                    + player.getHand().getTotal());

            System.out.print("Choose Hit or Stand: ");

            String choice = scanner.nextLine().trim();

            if (choice.equalsIgnoreCase("hit")) {

                player.setAction(Action.HIT);

                // Draw a card
                PlayingCard card = dealer.dealCard(deck);

                player.hit(card);

                System.out.println("You received: " + card);

                System.out.println("Your new total: "
                        + player.getHand().getTotal());

                player.play();

            }
            else if (choice.equalsIgnoreCase("stand")) {

                player.setAction(Action.STAND);

                player.play();

                System.out.println("You chose to stand.");

            }
            else {

                System.out.println("Invalid choice. Enter Hit or Stand.");
            }
        }
       
        // Check whether player busted
        if (player.getStatus() == PlayerStatus.BUST) {

            declareWinner();
            return;
        }

        // Check whether player reached 21
        if (player.getStatus() == PlayerStatus.BLACKJACK) {

            System.out.println("Blackjack!");

            declareWinner();
            return;
        }   
        
    


        // Step 6: Check dealer's initial total
        if (dealer.getHand().getTotal() == 21) {

            declareWinner();
            return;
        }

        //Dealer hits until reaching 17
        dealer.play(deck);    
        
        //Final Totals
        System.out.println(player.getName() + "'s total: "
                + player.getHand().getTotal());

        System.out.println("Dealer's total: "
                + dealer.getHand().getTotal());

        //Declare winner
        declareWinner(); 
    }
    
    
    
    @Override
    public void declareWinner() {

        System.out.println("\n======Game Over=======");
        //Reveal dealer's second card
        //System.out.println("\n--- Dealer's Turn ---");
        System.out.println("Dealer reveals the hidden card:");

        for (Card card : dealer.getHand().getCards()) {
            System.out.println(card);
        }
        
        System.out.println();
        System.out.println("Player's cards: ");
        for(Card card: player.getHand().getCards()){
            System.out.println(card);
        }
        System.out.println();
        
        //System.out.println("Dealer's total: "
               // + dealer.getHand().getTotal());
        
        System.out.println(player.getName() + "'s Final Total: "
        + player.getHand().getTotal());

        System.out.println("Dealer's Final Total: "
        + dealer.getHand().getTotal());

        System.out.println("--------------------------------");
        if (player.getStatus() == PlayerStatus.BUST) {
            System.out.println("Dealer wins! Player busted.");
        } else if (dealer.getStatus() == PlayerStatus.BUST) {
            System.out.println("Player wins! Dealer busted.");
        }else if (dealer.getStatus() == PlayerStatus.BLACKJACK) {
            System.out.println("Dealer wins with Blackjack!");
        }else if (player.getStatus() == PlayerStatus.BLACKJACK) {
            System.out.println("Player wins with Blackjack!");
        }else if (player.hand.getTotal() > dealer.hand.getTotal()) {
            System.out.println(player.getName()+" wins!");
        } else if (dealer.hand.getTotal() > player.hand.getTotal()) {
            System.out.println("Dealer wins!");
        } else {
            System.out.println("It's a tie!");
        }
    }
}
