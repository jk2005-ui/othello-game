package ca.utoronto.utm.assignment1.othello;

/**
 * The goal here is to print out the probability that Random wins and Greedy
 * wins as a result of playing 10000 games against each other with P1=Random and
 * P2=Greedy. What is your conclusion, which is the better strategy?
 * @author arnold
 *
 */
public class OthelloControllerRandomVSGreedy {

	private static final int numGames = 10000;

	private char simulateGame(){
		Othello othello = new Othello();
		PlayerRandom player1 = new PlayerRandom(othello, OthelloBoard.P1);
		PlayerGreedy player2 = new PlayerGreedy(othello, OthelloBoard.P2);
		while (!othello.isGameOver()){
			Move move = null;
			char whosTurn = othello.getWhosTurn();
			// case 1: no ones turn, i.e., game over, exit
			if (whosTurn != OthelloBoard.P1 && whosTurn != OthelloBoard.P2) {
				break;
			}
			if (whosTurn == OthelloBoard.P1) {
				move = player1.getMove(); // random player 1 moves
			}
			if (whosTurn == OthelloBoard.P2) {
				move = player2.getMove(); // greedy player 2 moves
			}
			if (!othello.move(move.getRow(), move.getCol())) {
				break;
			}
			othello.move(move.getRow(), move.getCol()); // make sure move happens on board
		}
		return othello.getWinner();
	}

	public void play() {
		int p1wins = 0, p2wins = 0, ties = 0;
		for (int i = 0; i < numGames; i++) {
			char winner = simulateGame();
			if (winner == OthelloBoard.P1) {
				p1wins++;
			} else if (winner == OthelloBoard.P2) {
				p2wins++;
			}
			else{
				ties++;
			}
		}
		System.out.println("Probability P1 wins=" + (float) p1wins / numGames);
		System.out.println("Probability P2 wins=" + (float) p2wins / numGames);
	}

	public static void main(String[] args) {
		new OthelloControllerRandomVSGreedy().play();
	}
}
