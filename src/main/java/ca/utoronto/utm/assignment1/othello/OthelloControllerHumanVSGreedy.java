package ca.utoronto.utm.assignment1.othello;

/**
 * This controller uses the Model classes to allow the Human player P1 to play
 * the computer P2. The computer, P2 uses a greedy strategy.
 *
 * @author arnold
 *
 */
public class OthelloControllerHumanVSGreedy {

    /**
     * Run main to play a Human (P1) against the computer P2.
     * The computer uses a greedy strategy, that is, it picks the first
     * move which maximizes its number of token on the board.
     * The output should be almost identical to that of OthelloControllerHumanVSHuman.
     * @param args
     */

    protected Othello othello;
    PlayerHuman player1;
    PlayerGreedy player2;

    /**
     * constructs a new OthelloController with a new Othello game, ready to play
     * with one human user against a greedy player at the console.
     */
    public OthelloControllerHumanVSGreedy() {
        this.othello = new Othello();
        this.player1 = new PlayerHuman(this.othello, OthelloBoard.P1);
        this.player2 = new PlayerGreedy(this.othello, OthelloBoard.P2);
    }

    public void play() {
        while (!othello.isGameOver()) {
            this.report(); // diplay curr board

            Move move = null;
            char whosTurn = othello.getWhosTurn(); //whose turn is it?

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

    //report who made the move
    private void reportMove(char whosTurn, Move move) {
        System.out.println(whosTurn + " makes move " + move + "\n");
    }

    // prints current board state, token counts for both players and whose turn is next
    private void report() {
        String s = othello.getBoardString() + OthelloBoard.P1 + ":"
                + othello.getCount(OthelloBoard.P1) + " "
                + OthelloBoard.P2 + ":" + othello.getCount(OthelloBoard.P2) + "  "
                + othello.getWhosTurn() + " moves next";
        System.out.println(s);
    }

    // prints the final board state, token counts, and the winner
    private void reportFinal() {
        String s = othello.getBoardString() + OthelloBoard.P1 + ":"
                + othello.getCount(OthelloBoard.P1) + " "
                + OthelloBoard.P2 + ":" + othello.getCount(OthelloBoard.P2)
                + "  " + othello.getWinner() + " won\n";
        System.out.println(s);
    }

    // start game
    public static void main(String[] args) {
        OthelloControllerHumanVSGreedy oc = new OthelloControllerHumanVSGreedy();
        oc.play();
    }
}
