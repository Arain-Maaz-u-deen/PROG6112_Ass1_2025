/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package memorycardgame;

//import org.junit.jupiter.api.Test;
//import static org.junit.jupiter.api.Assertions.*;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author arain
 */
public class memoryGameTest {
    
    public memoryGameTest() {
    }

    @Test
    public void testPeekValueReturnsCorrectCard() {
        memoryGame game = new memoryGame(2, 2);
        char peeked = game.board[0][0].peekValue();
        assertTrue("Peek value should be an uppercase letter", Character.isUpperCase(peeked));
    }

    @Test
    public void testRevealAndHideCard() {
        memoryGame game = new memoryGame(2, 2);
        game.board[0][0].reveal();
        assertTrue("Card should be revealed after reveal()", game.board[0][0].isRevealed());

        game.board[0][0].hide();
        assertFalse("Card should be hidden again after hide()", game.board[0][0].isRevealed());
    }

    @Test
    public void testMatchingLogic_Match() {
        memoryGame game = new memoryGame(2, 2);

        char value = game.board[0][0].peekValue();
        game.board[1][1] = new Card(value);

        game.board[0][0].reveal();
        game.board[1][1].reveal();

        assertTrue("Both matching cards should be revealed",
                   game.board[0][0].isRevealed() && game.board[1][1].isRevealed());
    }

    @Test
    public void testMatchingLogic_NoMatch() {
        memoryGame game = new memoryGame(2, 2);

        game.board[0][0] = new Card('A');
        game.board[1][1] = new Card('B');

        game.board[0][0].reveal();
        game.board[1][1].reveal();

        game.board[0][0].hide();
        game.board[1][1].hide();

        assertFalse("First card should be hidden again after mismatch", game.board[0][0].isRevealed());
        assertFalse("Second card should be hidden again after mismatch", game.board[1][1].isRevealed());
    }

    @Test
    public void testIsGameOver() {
        memoryGame game = new memoryGame(2, 2);

        game.board[0][0].reveal();
        game.board[0][1].reveal();
        game.board[1][0].reveal();
        game.board[1][1].reveal();

        assertTrue("Game should be over when all cards are revealed", game.checkGameOver());
    }
    
}
