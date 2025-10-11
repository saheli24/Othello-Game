package ca.utoronto.utm.assignment1.othello;

/**
 * PlayerGreedy makes a move by considering all possible moves that the player
 * can make. Each move leaves the player with a total number of tokens.
 * getMove() returns the first move which maximizes the number of
 * tokens owned by this player. In case of a tie, between two moves,
 * (row1,column1) and (row2,column2) the one with the smallest row wins. In case
 * both moves have the same row, then the smaller column wins.*
 * Example: Say moves (2,7) and (3,1) result in the maximum number of tokens for
 * this player. Then (2,7) is returned since 2 is the smaller row.*
 * Example: Say moves (2,7) and (2,4) result in the maximum number of tokens for
 * this player. Then (2,4) is returned, since the rows are tied, but (2,4) has
 * the smaller column.*
 * See the examples supplied in the assignment handout.*
 * @author arnold
 *
 */

public class PlayerGreedy {
    private Othello othello;
    private char player;

    /**
     * Constructs a PlayerGreedy for the othello game and given player.
     *
     * @param othello the current Othello game
     * @param player  the character representing this player's side
     */
    public PlayerGreedy(Othello othello, char player) {
        this.othello = othello;
        this.player = player;
    }

    /**
     * Returns the move that maximizes the player's token count after the move.
     * If many moves yield the same max score, the move with the smallest
     * row is chosen. If rows are equal, the move with the smaller column is chosen.
     *
     * @return the best move according to the greedy strategy, or null if no valid moves exist
     */
    public Move getMove() {
        Move idealMove = null;
        int highScore = -1;

        for (int row = 0; row < Othello.DIMENSION; row++) {
            for (int col = 0; col < Othello.DIMENSION; col++) {
                Othello copyGame = othello.copy();
                // uses copy of current othello board and tries all moves to get highest score
                if (copyGame.move(row, col)) {
                    int score = copyGame.getCount(player);

                    if (score > highScore) {
                        highScore = score;
                        idealMove = new Move(row, col);
                    } else if (score == highScore && idealMove != null) {
                        if (isBetter(row, col, idealMove)) {
                            highScore = score;
                            idealMove = new Move(row, col);
                        }
                    }
                }
            }
        }
        return idealMove;
    }

    /**
     * Determines whether the move at (row, col) is better than the current idealMove.
     * A move is better if it has a smaller row, or if rows are equal, a smaller column.
     *
     * @param row the row of the candidate's move
     * @param col the column of the candidate's move
     * @param idealMove the current best move
     * @return true if the candidate's move is better, false otherwise
     */
    private boolean isBetter(int row, int col, Move idealMove) {

        if (row < idealMove.getRow()) {
            return true;
        } else if (row == idealMove.getRow() && col < idealMove.getCol()) {
            return true;
        } else {
            return false;
        }
    }
}
