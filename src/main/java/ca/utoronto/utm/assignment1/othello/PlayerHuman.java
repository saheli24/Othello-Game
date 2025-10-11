package ca.utoronto.utm.assignment1.othello;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * A player that interacts with the console by manually inputting moves for the Othello game.
 *
 * This player prompts the user to enter a row and column between 0–7 for their move.
 * Input is validated to ensure it falls within the board boundaries.
 *
 * @author arnold
 *
 */
public class PlayerHuman {
	
	private static final String INVALID_INPUT_MESSAGE = "Invalid, please enter 1-8";
	private static final String IO_ERROR_MESSAGE = "I/O Error";
	private static BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));

	private Othello othello;
	private char player;

    /**
     * Constructs a PlayerHuman for the specified game and player side.
     *
     * @param othello the current Othello game instance
     * @param player  the character representing this player's side
     */
	public PlayerHuman(Othello othello, char player) {
		
		this.othello = othello;
		this.player = player;
	}

    /**
     * Prompts the user to enter a row and column for their move.
     *
     * @return a move object representing the user's chosen coordinates
     */
	public Move getMove() {
		
		int row = getMove("row: ");
		int col = getMove("col: ");
		return new Move(row, col);
	}

    /**
     * Prompts the player for a valid integer input within 0–7.
     *
     * @param message the prompt message to display
     * @return the valid coordinates entered by the player, or -1 if an error occurs.
     */
	private int getMove(String message) {
		
		int move, lower = 0, upper = 7;
		while (true) {
			try {
				System.out.print(message);
				String line = PlayerHuman.stdin.readLine();
				move = Integer.parseInt(line);
				if (lower <= move && move <= upper) {
					return move;
				} else {
					System.out.println(INVALID_INPUT_MESSAGE);
				}
			} catch (IOException e) {
				System.out.println(INVALID_INPUT_MESSAGE);
				break;
			} catch (NumberFormatException e) {
				System.out.println(INVALID_INPUT_MESSAGE);
			}
		}
		return -1;
	}
}
