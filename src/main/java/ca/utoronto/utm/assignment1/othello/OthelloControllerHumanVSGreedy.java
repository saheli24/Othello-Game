package ca.utoronto.utm.assignment1.othello;

/**
 * This controller uses the Model classes to allow the Human player P1 to play
 * the computer P2. The computer, P2 uses a greedy strategy. This class extends
 * OthelloControllerHumanVSHuman and reuses its reporting and game loop structure.
 *
 * @author arnold
 *
 */
public class OthelloControllerHumanVSGreedy extends OthelloControllerHumanVSHuman {

    PlayerGreedy player2;

    /**
     * Constructs a new controller for PlayerHuman and PlayerGreedy othello game.
     * Initializes a new Othello game and sets up P2 as a PlayerGreedy.
     */
    public OthelloControllerHumanVSGreedy() {
        super();
        this.player2 = new PlayerGreedy(this.othello, OthelloBoard.P2);
    }

    /**
     * Executes the game loop for human vs greedy computer play.
     * Alternates turns between P1 and P2, displays the board,
     * prompts for moves, and applies them until the game is over.
     */
    public void play() {
        while (!othello.isGameOver()) {
            this.report();

            Move move = null;
            char whosTurn = othello.getWhosTurn();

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
     * The computer uses a greedy strategy, that is, it picks the first
     * move which maximizes its number of token on the board.
     * The output should be almost identical to that of OthelloControllerHumanVSHuman.
     * @param args
     */
    public static void main(String[] args) {
        OthelloControllerHumanVSGreedy oc = new OthelloControllerHumanVSGreedy();
        oc.play();
    }
}
