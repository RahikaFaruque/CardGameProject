/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca.sheridancollege.project.blackjack;

import java.util.Scanner;

/**
 *
 * @author rahik
 */
public class Main {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Let's play Blackjack!");
        System.out.print("Enter your name to start: ");
        String playerName = scanner.nextLine();
        
        BlackjackPlayer player = new BlackjackPlayer(playerName, new Hand());
        BlackjackDealer dealer = new BlackjackDealer(new Hand());
        BlackjackGame game = new BlackjackGame(player, dealer,scanner);
        
        game.play(); //deal cards, hit() also does updateStatus()
        
        scanner.close();
    }
}
