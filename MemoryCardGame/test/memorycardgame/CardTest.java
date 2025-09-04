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
public class CardTest {
    
    public CardTest() {
    }

@Test
    public void testCardInitiallyHidden() {
        Card card = new Card('A');
        assertFalse("Card should be hidden initially", card.isRevealed());
        assertEquals("Hidden card should display as X", 'X', card.getValue());
    }

    @Test
    public void testRevealCard() {
        Card card = new Card('B');
        card.reveal();
        assertTrue("Card should be revealed", card.isRevealed());
        assertEquals("Revealed card should show its value", 'B', card.getValue());
    }

    @Test
    public void testHideCard() {
        Card card = new Card('C');
        card.reveal();
        card.hide();
        assertFalse("Card should be hidden after calling hide()", card.isRevealed());
        assertEquals("Hidden card should display as X", 'X', card.getValue());
    }

    @Test
    public void testPeekValueAlwaysReturnsTrueValue() {
        Card card = new Card('D');
        assertEquals("peekValue should return actual value when hidden", 'D', card.peekValue());
        card.reveal();
        assertEquals("peekValue should return actual value when revealed", 'D', card.peekValue());
    }    
    
}
