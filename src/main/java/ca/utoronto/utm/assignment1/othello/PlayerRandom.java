package ca.utoronto.utm.assignment1.othello;

import java.util.ArrayList;
import java.util.Random;

/**
 * PlayerRandom makes a move by first determining all possible moves that this
 * player can make, putting them in an ArrayList, and then randomly choosing one
 * of them.
 *
 * @author arnold
 *
 */
public class PlayerRandom {
    private Othello othello;
    private char player;
	private Random rand = new Random();

    /**
     * Constructs a PlayerRandom for the specified game and player side.
     *
     * @param othello the current Othello game instance
     * @param player  the character representing this player's side
     */
    public PlayerRandom(Othello othello, char player) {
        this.othello = othello;
        this.player = player;
    }

    /**
     * Returns a randomly selected valid move for this player.
     *
     * The method checks every cell on the board to find valid moves,
     * adds them to a list, and randomly selects one.
     * If no valid moves are available, it returns null.
     *
     * @return a random selected valid move, or null if no moves are available
     */
	public Move getMove() {
        ArrayList<Move> allMoves = new ArrayList<>();
        for (int row = 0; row < Othello.DIMENSION; row++) {
            for (int col = 0; col < Othello.DIMENSION; col++) {
                // copy game to find all possible moves and add to list
                Othello copy = othello.copy();
                if (copy.move(row, col)) {
                    allMoves.add(new Move(row, col));
                }
            }
        }
        if (allMoves.isEmpty()) {
            return null;
        }
        int index = rand.nextInt(allMoves.size());
        return allMoves.get(index);
    }
}