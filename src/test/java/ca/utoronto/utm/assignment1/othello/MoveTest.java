package ca.utoronto.utm.assignment1.othello;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MoveTest {
    Move move;

    @BeforeEach
    void setUp() {
        move = new Move(3, 5);
    }

    @AfterEach
    void tearDown() {
    }

    @org.junit.jupiter.api.Test
    void getRow() {
        assertEquals(3, move.getRow(), "getRow");
    }

    @org.junit.jupiter.api.Test
    void getCol() {
        assertEquals(5, move.getCol(), "getCol");
    }

    @org.junit.jupiter.api.Test
    void testToString1() {
        assertEquals("(3,5)", move.toString(), "toString");
    }

    // More tests
    @org.junit.jupiter.api.Test
    void testNegativeCoordinates() {
        Move negativeMove = new Move(-1, -2);
        assertEquals(-1, negativeMove.getRow(), "negative row");
        assertEquals(-2, negativeMove.getCol(), "negative col");
        assertEquals("(-1,-2)", negativeMove.toString(), "toString with negative values");
    }

    @org.junit.jupiter.api.Test
    void testMaxCoordinates() {
        Move maxMove = new Move(7, 7); // 8x8 board max index
        assertEquals(7, maxMove.getRow(), "max row");
        assertEquals(7, maxMove.getCol(), "max col");
        assertEquals("(7,7)", maxMove.toString(), "toString max values");
    }

    @org.junit.jupiter.api.Test
    void testZeroCoordinates() {
        Move zeroMove = new Move(0, 0);
        assertEquals(0, zeroMove.getRow(), "zero row");
        assertEquals(0, zeroMove.getCol(), "zero col");
        assertEquals("(0,0)", zeroMove.toString(), "toString zero values");
    }
}
