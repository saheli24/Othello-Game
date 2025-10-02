package ca.utoronto.utm.assignment1.othello;

/**
 * Keep track of all of the tokens on the board. This understands some
 * interesting things about an Othello board, what the board looks like at the
 * start of the game, what the players tokens look like ('X' and 'O'), whether
 * given coordinates are on the board, whether either of the players have a move
 * somewhere on the board, what happens when a player makes a move at a specific
 * location (the opposite players tokens are flipped).
 *
 * Othello makes use of the OthelloBoard.
 *
 * @author arnold
 *
 */
public class OthelloBoard {

	public static final char EMPTY = ' ', P1 = 'X', P2 = 'O', BOTH = 'B';
	private int dim = 8;
	private char[][] board;

	public OthelloBoard(int dim) {
		this.dim = dim;
		board = new char[this.dim][this.dim];
		for (int row = 0; row < this.dim; row++) {
			for (int col = 0; col < this.dim; col++) {
				this.board[row][col] = EMPTY;
			}
		}
		int mid = this.dim / 2;
		this.board[mid - 1][mid - 1] = this.board[mid][mid] = P1;
		this.board[mid][mid - 1] = this.board[mid - 1][mid] = P2;
	}

	public int getDimension() {
		return this.dim;
	}

	/**
	 *
	 * @param player either P1 or P2
	 * @return P2 or P1, the opposite of player
	 */
	public static char otherPlayer(char player) {
		if (player == P1) {
            return P2;
        }
        else if (player == P2) {
            return P1;
        }
        else {
            return EMPTY;
        }

	}

	/**
	 *
	 * @param row starting row, in {0,...,dim-1} (typically {0,...,7})
	 * @param col starting col, in {0,...,dim-1} (typically {0,...,7})
	 * @return P1,P2 or EMPTY, EMPTY is returned for an invalid (row,col)
	 */
	public char get(int row, int col) {
		if (!validCoordinate(row,col)) {
            return EMPTY;
        } else {
            // return the token at the specified position
            return board[row][col];
        }
	}

	/**
	 *
	 * @param row starting row, in {0,...,dim-1} (typically {0,...,7})
	 * @param col starting col, in {0,...,dim-1} (typically {0,...,7})
	 * @return whether (row,col) is a position on the board. Example: (6,12) is not
	 *         a position on the board.
	 */
	private boolean validCoordinate(int row, int col) {
        // check if row and col are within board bounds
        if (row >= 0 && row <= this.dim - 1 && col >= 0 && col <= this.dim - 1) {
            return true;
        } else {
            return false;
        }
	}

	/**
	 * Check if there is an alternation of P1 next to P2, starting at (row,col) in
	 * direction (drow,dcol). That is, starting at (row,col) and heading in
	 * direction (drow,dcol), you encounter a sequence of at least one P1 followed
	 * by a P2, or at least one P2 followed by a P1. The board is not modified by
	 * this method. Why is this method important? If
	 * alternation(row,col,drow,dcol)==P1, then placing P1 right before (row,col),
	 * assuming that square is EMPTY, is a valid move, resulting in a collection of
	 * P2 being flipped.
	 *
	 * @param row  starting row, in {0,...,dim-1} (typically {0,...,7})
	 * @param col  starting col, in {0,...,dim-1} (typically {0,...,7})
	 * @param drow the row direction, in {-1,0,1}
	 * @param dcol the col direction, in {-1,0,1}
	 * @return P1, if there is an alternation P2 ...P2 P1, or P2 if there is an
	 *         alternation P1 ... P1 P2 in direction (dx,dy), EMPTY if there is no
	 *         alternation
	 */
	private char alternation(int row, int col, int drow, int dcol) {
        // check if starting position is valid
        if (!validCoordinate(row, col)) {
            return EMPTY;
        }
        // if starting position is EMPTY
        if (board[row][col] == EMPTY) {
            return EMPTY;
        }
        // get token at the starting position
        char startPlayer = board[row][col];
        char opp = otherPlayer(startPlayer); // return other players token
        boolean seenOpp = false; // not seen opponent's token

        // move one step in given direction
        int newRow = row + drow;
        int newCol = col + dcol;

        while (validCoordinate(newRow, newCol)) {
            char curr = board[newRow][newCol];

            // case 1: if we hit empty cell, the line is broken
            if (curr == EMPTY) {
                return EMPTY;
            }

            // case 2: if we reach starting player's token
            if (curr == startPlayer) {
                if (seenOpp) {
                    return opp;
                } else {
                    return EMPTY;
                }
            }

            // case 3: if we encounter opponent token
            if (curr == opp) {
                seenOpp = true;
            }

            newRow += drow;
            newCol += dcol;
        }
        // exit the board without completing valid alternation
        return EMPTY;
	}

	/**
	 * flip all other player tokens to player, starting at (row,col) in direction
	 * (drow, dcol). Example: If (drow,dcol)=(0,1) and player==O then XXXO will
	 * result in a flip to OOOO
	 *
	 * @param row    starting row, in {0,...,dim-1} (typically {0,...,7})
	 * @param col    starting col, in {0,...,dim-1} (typically {0,...,7})
	 * @param drow   the row direction, in {-1,0,1}
	 * @param dcol   the col direction, in {-1,0,1}
	 * @param player Either OthelloBoard.P1 or OthelloBoard.P2, the target token to
	 *               flip to.
	 * @return the number of other player tokens actually flipped, -1 if this is not
	 *         a valid move in this one direction, that is, EMPTY or the end of the
	 *         board is reached before seeing a player token.
	 */
	private int flip(int row, int col, int drow, int dcol, char player) {
        // check if starting cell valid
        if (!validCoordinate(row, col)) {
            return -1;
        }
        // check if the starting cell empty
        if (board[row][col] != EMPTY) {
            return -1;
        }
        int newRow = row + drow;
        int newCol = col + dcol;
        int count = 0;

        while (validCoordinate(newRow, newCol)) {
            // case 1: if we hit empty cell
            char  curr = board[newRow][newCol];
            if (curr == EMPTY) {
                return -1;
            }
            // case 2: if we reach player's own token
            if (curr == player) {
                if (count == 0) {
                    return -1;
                }

                for (int i = 1; i <= count; i++) {
                    int flipRow = row + i * drow;
                    int flipCol = col + i * dcol;
                    board[flipRow][flipCol] = player;
                }
                return count;
            }
            // case 3: if we encounter opponent token
            if (curr == otherPlayer(player)) {
                count++;
            }
            newRow += drow;
            newCol += dcol;
        }
        // reach edge of the board without completing valid flip
        return -1;
	}

	/**
	 * Return which player has a move (row,col) in direction (drow,dcol).
	 *
	 * @param row  starting row, in {0,...,dim-1} (typically {0,...,7})
	 * @param col  starting col, in {0,...,dim-1} (typically {0,...,7})
	 * @param drow the row direction, in {-1,0,1}
	 * @param dcol the col direction, in {-1,0,1}
	 * @return P1,P2,EMPTY
	 */
    //hasMove() for a direction
	private char hasMove(int row, int col, int drow, int dcol) {
        // check cell is within bounds and currently empty
        if (!validCoordinate(row, col) || board[row][col] != EMPTY) {
            return EMPTY;
        }

        // placing P1 and check if it would flip any P2 tokens
        board[row][col] = P1;
        char p1Result = alternation(row, col, drow, dcol);

        // placing P2 and check if it would flip any P1 tokens
        board[row][col] = P2;
        char p2Result = alternation(row, col, drow, dcol);

        // Restore the original empty state
        board[row][col] = EMPTY;
        // check if either player has a valid move
        boolean p1Valid = p1Result == P2;
        boolean p2Valid = p2Result == P1;

        // if both P1 and P2 have a valid capture here
        if (p1Valid && p2Valid) {
            return BOTH;
        }
        // if only P1 can make a valid capture
        else if (p1Valid) {
            return P1;
        } else if (p2Valid) {
            return P2;
        }
        // neither player can capture in this direction
        else {
            return EMPTY;
        }
	}

	/**
	 *
	 * @return whether P1,P2 or BOTH have a move somewhere on the board, EMPTY if
	 *         neither do.
	 */
    // hasMove() for whole board
	public char hasMove() {
        // track whether each player has at least one valid move
        boolean p1CanMove = false;
        boolean p2CanMove = false;

        // check every cell on board
        for (int row = 0; row < dim; row++) {
            for (int col = 0; col < dim; col++) {
                // skip non-empty cells
                if (board[row][col] != EMPTY) {
                    continue;
                }

                // check all 8 directions
                for (int drow = -1; drow <= 1; drow++) {
                    for (int dcol = -1; dcol <= 1; dcol++) {
                        // skip (0,0) direction, not a valid move
                        if (drow == 0 && dcol == 0) {
                            continue;
                        }

                        // check move valid in this direction
                        char result = hasMove(row, col, drow, dcol);

                        if (result == P1 || result == BOTH) {
                            p1CanMove = true;
                        }

                        if (result == P2 || result == BOTH) {
                            p2CanMove = true;
                        }

                        // if both players can move
                        if (p1CanMove && p2CanMove) {
                            return BOTH;
                        }
                    }
                }
            }
        }

        // which player(s) can move
        if (p1CanMove) {
            return P1;
        } else if (p2CanMove) {
            return P2;
        } else {
            return EMPTY;
        }
	}

	/**
	 * Make a move for player at position (row,col) according to Othello rules,
	 * making appropriate modifications to the board. Nothing is changed if this is
	 * not a valid move.
	 *
	 * @param row    starting row, in {0,...,dim-1} (typically {0,...,7})
	 * @param col    starting col, in {0,...,dim-1} (typically {0,...,7})
	 * @param player P1 or P2
	 * @return true if player moved successfully at (row,col), false otherwise
	 */
	public boolean move(int row, int col, char player) {
		// HINT: Use some of the above helper methods to get this methods
		// job done!!
        //check if move within bounds
        if (!validCoordinate(row, col)) {
            return false;
        }
        //check if cell is empty
        if (board[row][col] != EMPTY) {
            return false;
        }

        int totFlipped = 0;

        // check all 8 directions
        for (int drow = -1; drow <= 1; drow++) {
            for (int dcol = -1; dcol <= 1; dcol++) {
                // skip the (0,0) direction
                if (drow == 0 && dcol == 0) {
                    continue;
                }
                // trying to flip tokens in this direction
                int flipped = flip(row, col, drow, dcol, player);
                // count flipped tokens and add to total
                if (flipped > 0) {
                    totFlipped += flipped;
                }
            }
        }
        // at least one token was flipped, place the player's token
        if (totFlipped > 0) {
            board[row][col] = player;
            return true; // succesfully moved
        }
        // no tokens flipped
		return false;
	}

	/**
	 *
	 * @param player P1 or P2
	 * @return the number of tokens on the board for player
	 */
	public int getCount(char player) {
		int count = 0;
        for (int row = 0; row < dim; row++) {
            for (int col = 0; col < dim; col++) {
                // check current cell has player's token
                if (board[row][col] == player) {
                    count++;
                }
            }
        }
		return count;
	}

    public OthelloBoard copy() {
        // clone new board with the same dimension
        OthelloBoard clone = new OthelloBoard(this.dim);

        // copy each cell from the current game board to clone
        for (int row = 0; row < dim; row++) {
            for (int col = 0; col < dim; col++) {
                clone.board[row][col] = this.board[row][col]; // copy token at (row, col)
            }
        }

        // return the edited clone
        return clone;
    }


    /**
	 * @return a string representation of this, just the play area, with no
	 *         additional information. DO NOT MODIFY THIS!!
	 */
	public String toString() {
		/**
		 * See assignment web page for sample output.
		 */
		String s = "";
		s += "  ";
		for (int col = 0; col < this.dim; col++) {
			s += col + " ";
		}
		s += '\n';

		s += " +";
		for (int col = 0; col < this.dim; col++) {
			s += "-+";
		}
		s += '\n';

		for (int row = 0; row < this.dim; row++) {
			s += row + "|";
			for (int col = 0; col < this.dim; col++) {
				s += this.board[row][col] + "|";
			}
			s += row + "\n";

			s += " +";
			for (int col = 0; col < this.dim; col++) {
				s += "-+";
			}
			s += '\n';
		}
		s += "  ";
		for (int col = 0; col < this.dim; col++) {
			s += col + " ";
		}
		s += '\n';
		return s;
	}

	/**
	 * A quick test of OthelloBoard. Output is on assignment page.
	 *
	 * @param args
	 */
	public static void main(String[] args) {

		OthelloBoard ob = new OthelloBoard(8);
		System.out.println(ob.toString());
		System.out.println("getCount(P1)=" + ob.getCount(P1));
		System.out.println("getCount(P2)=" + ob.getCount(P2));
		for (int row = 0; row < ob.dim; row++) {
			for (int col = 0; col < ob.dim; col++) {
				ob.board[row][col] = P1;
			}
		}
		System.out.println(ob.toString());
		System.out.println("getCount(P1)=" + ob.getCount(P1));
		System.out.println("getCount(P2)=" + ob.getCount(P2));

		// Should all be blank
		for (int drow = -1; drow <= 1; drow++) {
			for (int dcol = -1; dcol <= 1; dcol++) {
				System.out.println("alternation=" + ob.alternation(4, 4, drow, dcol));
			}
		}

		for (int row = 0; row < ob.dim; row++) {
			for (int col = 0; col < ob.dim; col++) {
				if (row == 0 || col == 0) {
					ob.board[row][col] = P2;
				}
			}
		}
		System.out.println(ob.toString());

		// Should all be P2 (O) except drow=0,dcol=0
		for (int drow = -1; drow <= 1; drow++) {
			for (int dcol = -1; dcol <= 1; dcol++) {
				System.out.println("direction=(" + drow + "," + dcol + ")");
				System.out.println("alternation=" + ob.alternation(4, 4, drow, dcol));
			}
		}

		// Can't move to (4,4) since the square is not empty
		System.out.println("Trying to move to (4,4) move=" + ob.move(4, 4, P2));

		ob.board[4][4] = EMPTY;
		ob.board[2][4] = EMPTY;

		System.out.println(ob.toString());

		for (int drow = -1; drow <= 1; drow++) {
			for (int dcol = -1; dcol <= 1; dcol++) {
				System.out.println("direction=(" + drow + "," + dcol + ")");
				System.out.println("hasMove at (4,4) in above direction =" + ob.hasMove(4, 4, drow, dcol));
			}
		}
		System.out.println("who has a move=" + ob.hasMove());
		System.out.println("Trying to move to (4,4) move=" + ob.move(4, 4, P2));
		System.out.println(ob.toString());

	}
}
