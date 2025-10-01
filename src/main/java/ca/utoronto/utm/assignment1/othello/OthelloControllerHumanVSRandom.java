package ca.utoronto.utm.assignment1.othello;

/**
 * This controller uses the Model classes to allow the Human player P1 to play
 * the computer P2. The computer, P2 uses a random strategy. 
 * 
 * @author arnold
 *
 */
public class OthelloControllerHumanVSRandom {

	private final Othello othello;
	private final PlayerHuman player1;
	private final PlayerRandom player2;

	public OthelloControllerHumanVSRandom() {
		this.othello = new Othello();
		this.player1 = new PlayerHuman(this.othello, OthelloBoard.P1); // initialise new human player ("X")
		this.player2 = new PlayerRandom(this.othello, OthelloBoard.P2); // new random player ("O")
	}

    public void play() {
		while (!othello.isGameOver()){
			this.report();

			Move move = null; // currently no move
			char whosTurn = othello.getWhosTurn();
			if (whosTurn != OthelloBoard.P1 && whosTurn != OthelloBoard.P2) {
				break; // no one can move
			}
			if (whosTurn == OthelloBoard.P1) {
				move = player1.getMove(); // human player moves
			}
			if (whosTurn == OthelloBoard.P2) {
				move = player2.getMove(); // random player moves
			}
			reportMove(whosTurn, move);
            assert move != null;
            othello.move(move.getRow(), move.getCol());
		}
		reportFinal();
	}

	private void reportMove(char whosTurn, Move move) {
		System.out.println(whosTurn + " makes move " + move + "\n");
	}


	private void report(){
		String s = othello.getBoardString() + OthelloBoard.P1 + ":"
				+ othello.getCount(OthelloBoard.P1) + " "
				+ OthelloBoard.P2 + ":" + othello.getCount(OthelloBoard.P2) + "  "
				+ othello.getWhosTurn() + " moves next";
		System.out.println(s);
	}

	private void reportFinal(){
		String s = othello.getBoardString() + OthelloBoard.P1 + ":"
				+ othello.getCount(OthelloBoard.P1) + " "
				+ OthelloBoard.P2 + ":" + othello.getCount(OthelloBoard.P2)
				+ "  " + othello.getWinner() + " won\n";
		System.out.println(s);
	}


	public static void main(String[] args) {
		OthelloControllerHumanVSRandom oc = new OthelloControllerHumanVSRandom();
		oc.play(); // this should work
	}
}
