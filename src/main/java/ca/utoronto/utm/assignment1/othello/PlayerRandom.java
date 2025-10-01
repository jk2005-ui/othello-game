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
	
	private final Random rand = new Random();
	private final Othello othello;
	private final char player; // could be either P1 or P2

	public PlayerRandom(Othello othello, char player) {
		this.othello = othello;
		this.player = player; // this player plays "O" or "X"
	}

	public Move getMove() {
		// case 1: not this players turn
		if (othello.getWhosTurn() != player) {
			return new Move(-1,-1);
		}
		// create new arrarylist of type moves to store valid combinations
		ArrayList<Move> validMoves = new ArrayList<>();
		OthelloBoard original = othello.getBoard();
		for (int row=0; row<Othello.DIMENSION; row++){
			for (int col=0; col<Othello.DIMENSION; col++){
				if (original.get(row, col) != OthelloBoard.EMPTY) {
					continue; // make sure it is an empty square else continue
				}
				OthelloBoard copy = new OthelloBoard(original);
				if (copy.move(row, col, player)){
					validMoves.add(new Move(row, col)); // add move to arraylist if valid
				}
			}
		}
		// no legal moves
		if (validMoves.isEmpty()) {
			return new Move(-1,-1); // no move
		}
		return validMoves.get(rand.nextInt(validMoves.size())); // pick a random move from the list
	}
}
