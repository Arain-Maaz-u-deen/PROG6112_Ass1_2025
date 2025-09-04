/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package memorycardgame;

/**
 *
 * @author arain
 */
import java.util.Random;
import java.util.Scanner;

public class memoryGame {
    
    protected Card[][] board;
    protected int rows;
    protected int cols;
    protected int turns;
    
    // Constructor
    public memoryGame(int rows, int cols) 
    {
        this.rows = rows;
        this.cols = cols;
        this.turns = 0;
        board = new Card[rows][cols];
        initialiseBoard();
    }
    
    private void initialiseBoard()
    {
        int totalPairs = (rows * cols) / 2;
        char[] values = new char[rows * cols];
        
       
        for (int i = 0; i < totalPairs; i++) 
        {
            values[2 * i] = (char) ('A' + i);
            values[2 * i + 1] = (char) ('A' + i);
        }
        
       
        for (int r = 0; r < rows; r++) 
        {
            for (int c = 0; c < cols; c++) 
            {
                int randIndex;
                
                do {
                    randIndex = (int) (Math.random() * values.length);
                } 
                while (values[randIndex] == 0); 
                
                board[r][c] = new Card(values[randIndex]); 
                values[randIndex] = 0; 
            }
        } 
    }
    
    
    protected void displayBoard() 
    {
        for (int r = 0; r < rows; r++) 
        {
            for (int c = 0; c < cols; c++)
            {
                System.out.print(board[r][c].getValue() + "  ");
            }
            System.out.println("");
        }
    }
    
    
    private boolean isGameOver() 
    {
        for (int r = 0; r < rows; r++) 
        {
            for (int c = 0; c < cols; c++) 
            {
                if (!board[r][c].isRevealed()) 
                {
                    return false;
                }
            }
        }
        return true;
    }
    
    ////////////////////////////////////////////////////////
    public void play()
    {
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to the Memory Card Matching Game!");
        System.out.println("-----------------------------------------");
        
        while (!isGameOver()) 
        {
            displayBoard();
            
            System.out.println("\nTurn " + (turns + 1) + ":");

            int r1 = -1, c1 = -1;
            
            do {
                System.out.print("Enter first card position (row col): ");
                
            if (input.hasNextInt())
            {
                r1 = input.nextInt() - 1;
            } else {
                input.next(); 
                r1 = -1;
                continue;
            }
            if (input.hasNextInt()) {
                c1 = input.nextInt() - 1;
            } else {
                input.next(); 
                c1 = -1;
            }
        } 
            while (r1 < 0 || r1 >= rows || c1 < 0 || c1 >= cols || board[r1][c1].isRevealed());

        board[r1][c1].reveal();
        displayBoard();

        int r2 = -1, c2 = -1;
        
        do {
            System.out.print("Enter second card position (row col): ");
            if (input.hasNextInt()) {
                r2 = input.nextInt() - 1;
            } else {
                input.next();
                r2 = -1;
                continue;
            }
            if (input.hasNextInt()) {
                c2 = input.nextInt() - 1;
            } else {
                input.next();
                c2 = -1;
            }
        } while (r2 < 0 || r2 >= rows || c2 < 0 || c2 >= cols || board[r2][c2].isRevealed() || (r2 == r1 && c2 == c1));

        board[r2][c2].reveal();
        displayBoard();

  
        if (board[r1][c1].peekValue() == board[r2][c2].peekValue()) {
            System.out.println("It's a match!");
        } else {
            System.out.println("Not a match.");
            board[r1][c1].hide();
            board[r2][c2].hide();
        }

        turns++;
    }

    System.out.println("\nGame Over!");
    System.out.println("You matched all pairs in " + turns + " turns.");
}
    
    // for testing
    public boolean checkGameOver()
    {
        return isGameOver(); 
    }


}
