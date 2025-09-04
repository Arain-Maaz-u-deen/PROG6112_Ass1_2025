/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package memorycardgame;

/**
 *
 * @author arain
 */
public class Card {
    
    private char value;
    private boolean revealed;


    public Card(char value) 
    {
        this.value = value;
        this.revealed = false;
    }
    
    public char getValue() 
    {
        if (revealed) {
            return value;
        } else {
            return 'X'; 
        }
    }
    
    public char peekValue()
    {
        return value;
    }
    
    public void reveal() 
    {
        this.revealed = true;
    }

    public void hide() 
    {
        this.revealed = false;
    }
    
    public boolean isRevealed() 
    {
        return revealed;
    }
    
}
