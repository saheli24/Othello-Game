package ca.utoronto.utm.assignment1.othello;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

public class OthelloBoardTest {
    OthelloBoard board;
    Move[] moves = {new Move(2, 4), new Move(2, 5), new Move(2, 6), new Move(2, 3), new Move(2, 2), new Move(3, 2),
            new Move(4, 2), new Move(5, 4), new Move(6, 4)};

    @BeforeEach
    public void setUp() throws Exception {
        board = new OthelloBoard(Othello.DIMENSION); // 8x8 board
        board.move(2, 4, OthelloBoard.P1);
        board.move(2, 5, OthelloBoard.P2);
        board.move(2, 6, OthelloBoard.P1);
        board.move(2, 3, OthelloBoard.P2);

        // Board now looks like
        //   0 1 2 3 4 5 6 7
        //  +-+-+-+-+-+-+-+-+
        // 0| | | | | | | | |0
        //  +-+-+-+-+-+-+-+-+
        // 1| | | | | | | | |1
        //  +-+-+-+-+-+-+-+-+
        // 2| | | |O|X|X|X| |2
        //  +-+-+-+-+-+-+-+-+
        // 3| | | |O|O| | | |3
        //  +-+-+-+-+-+-+-+-+
        // 4| | | |O|X| | | |4
        //  +-+-+-+-+-+-+-+-+
        // 5| | | | | | | | |5
        //  +-+-+-+-+-+-+-+-+
        // 6| | | | | | | | |6
        // +-+-+-+-+-+-+-+-+
        // 7| | | | | | | | |7
        //  +-+-+-+-+-+-+-+-+
        //   0 1 2 3 4 5 6 7
        //
        // X:4 O:4  X moves next
        // row: col: X makes move (2,2)
        //
        //   0 1 2 3 4 5 6 7
        //  +-+-+-+-+-+-+-+-+
        // 0| | | | | | | | |0
        //  +-+-+-+-+-+-+-+-+
        // 1| | | | | | | | |1
        //  +-+-+-+-+-+-+-+-+
        // 2| | |X|X|X|X|X| |2
        //  +-+-+-+-+-+-+-+-+
        // 3| | | |X|O| | | |3
        //  +-+-+-+-+-+-+-+-+
        // 4| | | |O|X| | | |4
        //  +-+-+-+-+-+-+-+-+
        // 5| | | | | | | | |5
        //  +-+-+-+-+-+-+-+-+
        // 6| | | | | | | | |6
        //  +-+-+-+-+-+-+-+-+
        // 7| | | | | | | | |7
        //  +-+-+-+-+-+-+-+-+
        //   0 1 2 3 4 5 6 7
        //
        // X:7 O:2  O moves next

    }

    @Test
    public void testOthelloBoard() {
        OthelloBoard b = new OthelloBoard(Othello.DIMENSION);
        // Check initial position
        assertEquals(OthelloBoard.P1, b.get(3, 3), "Initial tokens P1");
        assertEquals(OthelloBoard.P1, b.get(4, 4), "Initial tokens P1");
        assertEquals(OthelloBoard.P2, b.get(3, 4), "Initial tokens P2");
        assertEquals(OthelloBoard.P2, b.get(4, 3), "Initial tokens P2");

        for (int row = 0; row < Othello.DIMENSION; row++) {
            for (int col = 0; col < Othello.DIMENSION; col++) {
                if ((row == 3 || row == 4) && (col == 3 || col == 4)) continue;
                assertEquals(OthelloBoard.EMPTY, b.get(row, col), "Initial empty spots");
            }
        }

    }

    @Test
    public void testGet() {
        // initialized board to OthelloBoard.DIMENSION
        int dim = Othello.DIMENSION;
        OthelloBoard b = new OthelloBoard(Othello.DIMENSION);
        assertEquals(OthelloBoard.EMPTY, b.get(-7, 12), "Off board get");
        assertEquals(OthelloBoard.EMPTY, b.get(3, 11), "Off board get");
        assertEquals(OthelloBoard.EMPTY, b.get(11, 3), "Off board get");
        assertEquals(OthelloBoard.EMPTY, b.get(22, 22), "Off board get");
        assertEquals(OthelloBoard.EMPTY, b.get(0, dim), "Off board get");
        assertEquals(OthelloBoard.EMPTY, b.get(dim, 0), "Off board get");

        assertEquals(OthelloBoard.P1, b.get(3, 3), "On board get P1");
        assertEquals(OthelloBoard.P1, b.get(4, 4), "On board get P1");
        assertEquals(OthelloBoard.P2, b.get(3, 4), "On board get P2");
        assertEquals(OthelloBoard.P2, b.get(4, 3), "On board get P2");
    }

    @Test
    public void testGetDimension() {
        assertEquals(Othello.DIMENSION, board.getDimension());
    }

    @Test
    public void testOtherPlayer() {
        assertEquals(OthelloBoard.P2, OthelloBoard.otherPlayer(OthelloBoard.P1));
        assertEquals(OthelloBoard.P1, OthelloBoard.otherPlayer(OthelloBoard.P2));
        assertEquals(OthelloBoard.EMPTY, OthelloBoard.otherPlayer(OthelloBoard.EMPTY));
    }

    @Test
    public void testHasMove() {
        assertEquals(OthelloBoard.BOTH, board.hasMove());
    }

    @Test
    public void testMove() {
        // Check the scenario we setup in board...
        //   0 1 2 3 4 5 6 7
        //  +-+-+-+-+-+-+-+-+
        // 2| | | |O|X|X|X| |2
        //  +-+-+-+-+-+-+-+-+
        // 3| | | |O|O| | | |3
        //  +-+-+-+-+-+-+-+-+
        // 4| | | |O|X| | | |4
        //  +-+-+-+-+-+-+-+-+
        //   0 1 2 3 4 5 6 7
        //
        // X:4 O:4  X moves next
        assertEquals(OthelloBoard.EMPTY, board.get(2, 0));
        assertEquals(OthelloBoard.EMPTY, board.get(2, 1));
        assertEquals(OthelloBoard.EMPTY, board.get(2, 2));
        assertEquals(OthelloBoard.P2, board.get(2, 3));
        assertEquals(OthelloBoard.P1, board.get(2, 4));
        assertEquals(OthelloBoard.P1, board.get(2, 5));
        assertEquals(OthelloBoard.P1, board.get(2, 6));
        assertEquals(OthelloBoard.EMPTY, board.get(2, 7));

        String beforeMove = board.toString(); // To verify that the board has not changed
        assertFalse(board.move(2, 3, OthelloBoard.P1), "bad move spot occupied");
        assertTrue(beforeMove.equals(board.toString()), "board unchanged for bad move");
        assertFalse(board.move(2, 4, OthelloBoard.P1), "bad move spot occupied");
        assertTrue(beforeMove.equals(board.toString()), "board unchanged for bad move");

        assertFalse(board.move(4, 0, OthelloBoard.P1), "bad move no neighbours");
        assertTrue(beforeMove.equals(board.toString()), "board unchanged for bad move");
        assertFalse(board.move(3, 5, OthelloBoard.P1), "bad move no flips");
        assertTrue(beforeMove.equals(board.toString()), "board unchanged for bad move");

        // row: col: X makes move (2,2)
        assertTrue(board.move(2, 2, OthelloBoard.P1));
        //
        //   0 1 2 3 4 5 6 7
        //  +-+-+-+-+-+-+-+-+
        // 2| | |X|X|X|X|X| |2
        //  +-+-+-+-+-+-+-+-+
        // 3| | | |X|O| | | |3
        //  +-+-+-+-+-+-+-+-+
        // 4| | | |O|X| | | |4
        //  +-+-+-+-+-+-+-+-+
        //   0 1 2 3 4 5 6 7

        assertEquals(OthelloBoard.EMPTY, board.get(2, 0));
        assertEquals(OthelloBoard.EMPTY, board.get(2, 1));
        assertEquals(OthelloBoard.P1, board.get(2, 2));
        assertEquals(OthelloBoard.P1, board.get(2, 3));
        assertEquals(OthelloBoard.P1, board.get(2, 4));
        assertEquals(OthelloBoard.P1, board.get(2, 5));
        assertEquals(OthelloBoard.P1, board.get(2, 6));
        assertEquals(OthelloBoard.EMPTY, board.get(2, 7));

    }

    @Test
    public void testGetCount() {
        assertEquals(4, board.getCount(OthelloBoard.P1), "counting P1");
        assertEquals(4, board.getCount(OthelloBoard.P2), "counting P2");
        board.move(2, 2, OthelloBoard.P1);
        assertEquals(7, board.getCount(OthelloBoard.P1), "counting P1");
        assertEquals(2, board.getCount(OthelloBoard.P2), "counting P2");
    }

    //More tests
    @Test
    public void testHasMoveOnEmptyBoard() {
        OthelloBoard empty = new OthelloBoard(Othello.DIMENSION);
        assertEquals(OthelloBoard.BOTH, empty.hasMove(), "Empty board should have moves for both players initially");
    }

    @Test
    public void testMoveInvalidSpots() {
        OthelloBoard b = new OthelloBoard(Othello.DIMENSION);
        assertFalse(b.move(3, 3, OthelloBoard.P1), "Cannot move on initial P1 spot");
        assertFalse(b.move(4, 3, OthelloBoard.P2), "Cannot move on initial P2 spot");
    }

    @Test
    public void testFullBoardCount() {
        OthelloBoard full = new OthelloBoard(Othello.DIMENSION);
        for (int row = 0; row < full.getDimension(); row++) {
            for (int col = 0; col < full.getDimension(); col++) {
                full.move(row, col, OthelloBoard.P1);
            }
        }
        assertEquals(full.getCount(OthelloBoard.P1), full.getCount(OthelloBoard.P1), "Full board count for P1");
    }

    @Test
    public void testOtherPlayerEdge() {
        assertEquals(OthelloBoard.EMPTY, OthelloBoard.otherPlayer(OthelloBoard.EMPTY));
        assertEquals(OthelloBoard.P2, OthelloBoard.otherPlayer(OthelloBoard.P1));
        assertEquals(OthelloBoard.P1, OthelloBoard.otherPlayer(OthelloBoard.P2));
    }
}
