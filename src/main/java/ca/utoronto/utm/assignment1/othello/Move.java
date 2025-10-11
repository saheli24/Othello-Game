package ca.utoronto.utm.assignment1.othello;
/**
 *
 * @author arnold
 *
 */

/**
 * Represents a move in Othello with a specific row and column.
 * Instances of this class are immutable.
 * This class is used to track player moves on the board and
 * to check the validity of moves within OthelloBoard.
 * It provides access to the row and column of the move and
 * a string representation for display during the game.
 */
public class Move {
    private int row, col;

    /**
     * Creates a new Move at the given row and column.
     *
     * @param row the row index (0-based)
     * @param col the column index (0-based)
     */
    public Move(int row, int col) {
        this.row = row;
        this.col = col;
    }

    /**
     * Returns the row of this move.
     *
     * @return the row index
     */
    public int getRow() {
        return row;
    }

    /**
     * Returns the column of this move.
     *
     * @return the column index
     */
    public int getCol() {
        return col;
    }

    /**
     * Returns a string of the move in the format (row,col).
     *
     * @return a string of this move.
     */
    public String toString() {
        return "(" + this.row + "," + this.col + ")";
    }
}
