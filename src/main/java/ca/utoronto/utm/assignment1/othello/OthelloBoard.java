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

	/** Copy constructor in OthelloBoard using Othelloboard
	 * as a dimension to simulate copy of a game for supporting
	 * classes
	 * @param other a copy of the Othelloboard game
	 */
	public OthelloBoard(OthelloBoard other) {
		this.dim = other.dim;
		this.board = new char[this.dim][this.dim];
		for (int r = 0; r < this.dim; r++) {
			for (int c = 0; c < this.dim; c++) {
				this.board[r][c] = other.board[r][c];
			}
		}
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
		} else if (player == P2) {
			return P1;
		}
		return EMPTY;
	}

	/**
	 * 
	 * @param row starting row, in {0,...,dim-1} (typically {0,...,7})
	 * @param col starting col, in {0,...,dim-1} (typically {0,...,7})
	 * @return P1,P2 or EMPTY, EMPTY is returned for an invalid (row,col)
	 */
	public char get(int row, int col) {
		if (!validCoordinate(row,col)) {
			return EMPTY; // ensures dimensions are within bounds if not returns empty!
		}
		return board[row][col]; // dimensions within bounds returns P1 or P2 depending on who is there
	}

	/**
	 * 
	 * @param row starting row, in {0,...,dim-1} (typically {0,...,7})
	 * @param col starting col, in {0,...,dim-1} (typically {0,...,7})
	 * @return whether (row,col) is a position on the board. Example: (6,12) is not
	 *         a position on the board.
	 */
	private boolean validCoordinate(int row, int col) {
		return row >= 0 && row < this.dim && col >= 0 && col < this.dim;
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
		// drow and dcol are moving vectors i.e., (0,1) to move right
		// Case 1: (0, 0) can NOT be a case as it is no move
		if (drow == 0 && dcol == 0) {
			return EMPTY;
		}
		// Case 2: no valid coord as it is off the board
		if (!validCoordinate(row,col)) {
			return EMPTY;
		}
		// figure out which player is playing at row and col
		char startingPlayer = board[row][col];
		if (startingPlayer != P1 && startingPlayer != P2) {
			return EMPTY; // square is empty no player so nothing to alternate
		}
		char secondPlayer = otherPlayer(startingPlayer); // second player
		// step forward using the drow and dcol vector given
		int rowUpdate = row + drow;
		int colUpdate = col + dcol;
		while (validCoordinate(rowUpdate, colUpdate) && get(rowUpdate, colUpdate) == startingPlayer) {
			rowUpdate += drow;
			colUpdate += dcol; // keep moving to correct direction to see how many of the first players
			// tokens are there
		}
		// Case 1: drow and dcol reach end and fall off board
		if (!validCoordinate(rowUpdate, colUpdate)) {
			return EMPTY;
		}
		// Case 2: find opposite players token at end
		if (get(rowUpdate, colUpdate) == secondPlayer) {
			return secondPlayer;
		}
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
		// same as alternation, first check if drow and dcol are valid, can't have no move
		if (drow == 0 && dcol == 0) {
			return -1;
		}
		char secondPlayer = otherPlayer(player);
		if (get(row, col) == player) {
			return -1; // first square must NOT be player square to be flippable
		}
		int rowTemp = row;
		int colTemp = col;
		// keep parsing on row and col until we encounter opponent tokens or reach invalid coordinate
		while (validCoordinate(rowTemp, colTemp) && get(rowTemp, colTemp) == secondPlayer) {
			rowTemp += drow;
			colTemp += dcol;
		}
		// check for cases if we ran off board or token is not players return -1
		if (!validCoordinate(rowTemp, colTemp) || get(rowTemp, colTemp) != player) {
			return -1;
		}
		// after checks we flip all pieces sandwiched between
		int flippedCount = 0;
		int rowFlipped = row;
		int colFlipped = col;
		while (rowFlipped != rowTemp || colFlipped != colTemp) {
			board[rowFlipped][colFlipped] = player; // flipped all pieces to current player
			flippedCount++;
			rowFlipped += drow;
			colFlipped += dcol;
		}
		return flippedCount;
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
	private char hasMove(int row, int col, int drow, int dcol) {
		// case 1: (0,0) --> no move
		if (drow == 0 && dcol == 0){
			return EMPTY;
		}
		// case 2: invalid coordinate or non empty space on board
		if (!validCoordinate(row,col) || get(row, col) != EMPTY) {
			return EMPTY;
		}
		int newRow = row + drow;
		int newCol = col + dcol;
		// alteration and check for sandwich if valid, will return P1 or P2 if valid
		return alternation(newRow, newCol, drow, dcol);
	}

	/**
	 * 
	 * @return whether P1,P2 or BOTH have a move somewhere on the board, EMPTY if
	 *         neither do.
	 */
	public char hasMove() {
		boolean p1HasMove = false;
		boolean p2HasMove = false;

		for (int row = 0; row < dim; row++) {
			for (int col = 0; col < dim; col++) {
				if (get(row, col) != EMPTY) {
					continue; // we can only put pieces on empty squares
				}
				for (int drow = -1; drow <= 1; drow++) {
					for (int dcol = -1; dcol <= 1; dcol++) {
						if (drow == 0 && dcol == 0) {
							continue; // can not have (0, 0) = no move
						}
						char result = hasMove(row, col, drow, dcol);
						if (result == P1) {
							p1HasMove = true;
						}
						else if (result == P2) {
							p2HasMove = true;
						}

						if (p1HasMove && p2HasMove) {
							return BOTH;
						}
					}
				}
			}
		}
		if (p1HasMove && !p2HasMove) {
			return P1;
		}
		if (p2HasMove && !p1HasMove) {
			return P2;
		}
		return EMPTY;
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
		// Case 1: check for player existence
		if (player != P1 && player != P2) {
			return false;
		}
		// case 2: invalid coordinate or non empty space on board
		if (!validCoordinate(row, col) || get(row, col) != EMPTY) {
			return false;
		}
		int totalFlipped = 0;
		// now check all 8 directions via vectors
		for (int drow = -1; drow <= 1; drow++){
			for (int dcol = -1; dcol <= 1; dcol++){
				// direction can not be (0, 0) check
				if (drow == 0 && dcol == 0) {
					continue;
				}
				char result = hasMove(row, col, drow, dcol); // figure out which player has move
				if (result != player){
					continue; // if invalid direction, we skip this direction
				}
				int newRow = row + drow;
				int newCol = col + dcol;
				int flipped = flip(newRow, newCol, drow, dcol, player);
				if (flipped > 0){
					totalFlipped += flipped; // accumalate total flipped ONLY if positive
				}
			}
		}
		if (totalFlipped > 0){
			board[row][col] = player; // places the new disk
			return true;
		}
		return false;
	}

	/**
	 * 
	 * @param player P1 or P2
	 * @return the number of tokens on the board for player
	 */
	public int getCount(char player) {
		int count = 0;
		for (int row = 0; row < this.dim; row++) {
			for (int col = 0; col < this.dim; col++) {
				if (board[row][col] == player){
					count++;
				}
			}
		}
		return count;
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
