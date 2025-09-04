/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package memorycardgame;

/**
 *
 * @author arain
 */
import java.util.Scanner;

public class MemoryCardGame {

    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Choose board size:");
        System.out.println("1. Small (2x3)");
        System.out.println("2. Large (3x4)");
        System.out.print("Enter choice: ");
        int choice = input.nextInt();
        
        memoryGame game;
        
        if (choice == 1) {
            game = new smallBoard();
        } else {
            game = new largeBoard();
        }
        
        game.play();
    }
    
}
