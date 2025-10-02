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

    // constructor for PlayerRandom
    public PlayerRandom(Othello othello, char player) {
        this.othello = othello;
        this.player = player;
    }

	public Move getMove() {
        ArrayList<Move> allMoves = new ArrayList<>();

        // check every cell for a valid move
        for (int row = 0; row < Othello.DIMENSION; row++) {
            for (int col = 0; col < Othello.DIMENSION; col++) {
                // copy game to try all possible moves
                Othello copy = othello.copy();
                if (copy.move(row, col)) {
                    allMoves.add(new Move(row, col)); // add valid move to list
                }
            }
        }

        // if no valid moves, return null
        if (allMoves.isEmpty()) {
            return null;
        }

        // randomly select one of the valid moves from list
        int index = rand.nextInt(allMoves.size());
        return allMoves.get(index);
    }
}