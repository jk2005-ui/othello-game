package ca.utoronto.utm.assignment1.othello;

/**
 * PlayerGreedy makes a move by considering all possible moves that the player
 * can make. Each move leaves the player with a total number of tokens.
 * getMove() returns the first move which maximizes the number of
 * tokens owned by this player. In case of a tie, between two moves,
 * (row1,column1) and (row2,column2) the one with the smallest row wins. In case
 * both moves have the same row, then the smaller column wins.
 * 
 * Example: Say moves (2,7) and (3,1) result in the maximum number of tokens for
 * this player. Then (2,7) is returned since 2 is the smaller row.
 * 
 * Example: Say moves (2,7) and (2,4) result in the maximum number of tokens for
 * this player. Then (2,4) is returned, since the rows are tied, but (2,4) has
 * the smaller column.
 * 
 * See the examples supplied in the assignment handout.
 * 
 * @author arnold
 *
 */

public class PlayerGreedy {
	private final Othello othello;
	private final char player;

    public PlayerGreedy(Othello othello, char player) {
        this.othello = othello;
        this.player = player;
    }

/* Compute the move that flips the most pieces of the other player
* by simulating all possible moves
 */
    public Move getMove() {
		int finalRow = -1;
		int finalColumn = -1;
		int finalScore = 0;
		if (othello.getWhosTurn() != player) {
			return new Move(-1, -1); // not the players turn so no move made
		}
		// now we scan all 8 vectors
		for (int row = 0; row < Othello.DIMENSION; row++) {
			for (int col = 0; col < Othello.DIMENSION; col++) {
				Othello copy = new Othello(); // new copy of othello to make simulations
			}
		}
		return null;
	}
}
