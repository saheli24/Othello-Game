package ca.utoronto.utm.assignment1.othello;

/**
 * The goal here is to print out the probability that Random wins and Greedy
 * wins as a result of playing 10000 games against each other with P1=Random and
 * P2=Greedy. What is your conclusion, which is the better strategy?
 *
 * Conclusion: the P2 (PlayerGreedy) has a better strategy
 * @author arnold
 *
 */

/**
 * Simulates 10,000 games of Othello where one players uses a random strategy
 * and the other player uses a greedy strategy.
 * This experiment evaluates whether the first player (P1) or second player (P2)
 * has a statistical advantage when both play. The results are printed as the
 * probability of each player winning.
 */
public class OthelloControllerRandomVSGreedy {

    /**
     * Run main to execute the simulation and print out the two line results.
     * Output looks like:
     * Probability P1 wins=.75
     * Probability P2 wins=.20
     *
     * @param args
     */
    public static void main(String[] args) {

        int p1wins = 0, p2wins = 0, numGames = 10000;
        // Run the game for 1000 rounds
        for (int i = 0; i < numGames; i++) {
            Othello othello = new Othello();
            PlayerRandom randomPlayer = new PlayerRandom(othello, OthelloBoard.P1);
            PlayerGreedy greedyPlayer = new PlayerGreedy(othello, OthelloBoard.P2);

            // Play full game
            while (!othello.isGameOver()) {
                char whosTurn = othello.getWhosTurn();
                Move move = null;

                if (whosTurn == OthelloBoard.P1) {
                    move = randomPlayer.getMove();
                } else if (whosTurn == OthelloBoard.P2) {
                    move = greedyPlayer.getMove();
                }

                // If no valid move returned, skip turn
                if (move != null) {
                    othello.move(move.getRow(), move.getCol());
                }
            }

            // count the winner
            char winner = othello.getWinner();
            if (winner == OthelloBoard.P1) {
                p1wins++;
            } else if (winner == OthelloBoard.P2) {
                p2wins++;
            }
        }

        // Print results and put the count/number of game played total
        System.out.println("Probability P1 wins=" + (float) p1wins / numGames);
        System.out.println("Probability P2 wins=" + (float) p2wins / numGames);
    }
}
