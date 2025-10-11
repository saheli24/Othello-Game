package ca.utoronto.utm.assignment1.othello;

/**
 * This controller uses the Model classes to allow the Human player P1 to play
 * the computer P2. The computer, P2 uses a random strategy. This class extends
 * OthelloControllerHumanVSHuman and reuses its reporting and game loop structure.
 * 
 * @author arnold
 *
 */
public class OthelloControllerHumanVSRandom extends OthelloControllerHumanVSHuman {

    PlayerRandom player2;

    /**
     * Constructs a new OthelloController with a new Othello game,
     * ready to play with a human and a random computer player.
     */
    public OthelloControllerHumanVSRandom() {
        super();
        this.player2 = new PlayerRandom(this.othello, OthelloBoard.P2);
    }

    /**
     * Executes the game loop for human vs random computer play.
     * Alternates turns between P1 and P2, displays the board,
     * prompts for moves, and applies them until the game is over.
     */
    public void play() {
        while (!othello.isGameOver()) {
            this.report(); // diplay curr board

            Move move = null;
            char whosTurn = othello.getWhosTurn(); // whose turn?

            // get move from either player
            if (whosTurn == OthelloBoard.P1)
                move = player1.getMove();
            if (whosTurn == OthelloBoard.P2)
                move = player2.getMove();

            //display and apply move made
            this.reportMove(whosTurn, move);
            othello.move(move.getRow(), move.getCol());
        }
        this.reportFinal();
    }

    /**
     * Run main to play a Human (P1) against the computer P2.
     * The computer uses a random strategy, that is, it randomly picks
     * one of its possible moves.
     * The output should be almost identical to that of OthelloControllerHumanVSHuman.

     * @param args
     */
	public static void main(String[] args) {
		
		OthelloControllerHumanVSRandom oc = new OthelloControllerHumanVSRandom();
		oc.play(); // this should work
	}
}
