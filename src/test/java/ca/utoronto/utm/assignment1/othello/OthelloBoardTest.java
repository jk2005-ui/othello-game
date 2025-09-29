package ca.utoronto.utm.assignment1.othello;
import static ca.utoronto.utm.assignment1.othello.OthelloBoard.setCell;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

public class OthelloBoardTest {
    OthelloBoard board;
    Move[] moves = {new Move(2, 4), new Move(2, 5), new Move(2, 6), new Move(2, 3), new Move(2, 2), new Move(3, 2),
            new Move(4, 2), new Move(5, 4), new Move(6, 4)};

    @BeforeEach
    public void setUp() throws Exception {
        board = new OthelloBoard(Othello.DIMENSION); // 8x8 board
        board.move(2, 4, OthelloBoard.P1);
        board.move(2, 5, OthelloBoard.P2);
        board.move(2, 6, OthelloBoard.P1);
        board.move(2, 3, OthelloBoard.P2);

        // Board now looks like
        //   0 1 2 3 4 5 6 7
        //  +-+-+-+-+-+-+-+-+
        // 0| | | | | | | | |0
        //  +-+-+-+-+-+-+-+-+
        // 1| | | | | | | | |1
        //  +-+-+-+-+-+-+-+-+
        // 2| | | |O|X|X|X| |2
        //  +-+-+-+-+-+-+-+-+
        // 3| | | |O|O| | | |3
        //  +-+-+-+-+-+-+-+-+
        // 4| | | |O|X| | | |4
        //  +-+-+-+-+-+-+-+-+
        // 5| | | | | | | | |5
        //  +-+-+-+-+-+-+-+-+
        // 6| | | | | | | | |6
        // +-+-+-+-+-+-+-+-+
        // 7| | | | | | | | |7
        //  +-+-+-+-+-+-+-+-+
        //   0 1 2 3 4 5 6 7
        //
        // X:4 O:4  X moves next
        // row: col: X makes move (2,2)
        //
        //   0 1 2 3 4 5 6 7
        //  +-+-+-+-+-+-+-+-+
        // 0| | | | | | | | |0
        //  +-+-+-+-+-+-+-+-+
        // 1| | | | | | | | |1
        //  +-+-+-+-+-+-+-+-+
        // 2| | |X|X|X|X|X| |2
        //  +-+-+-+-+-+-+-+-+
        // 3| | | |X|O| | | |3
        //  +-+-+-+-+-+-+-+-+
        // 4| | | |O|X| | | |4
        //  +-+-+-+-+-+-+-+-+
        // 5| | | | | | | | |5
        //  +-+-+-+-+-+-+-+-+
        // 6| | | | | | | | |6
        //  +-+-+-+-+-+-+-+-+
        // 7| | | | | | | | |7
        //  +-+-+-+-+-+-+-+-+
        //   0 1 2 3 4 5 6 7
        //
        // X:7 O:2  O moves next

    }

    @Test
    public void testOthelloBoard() {
        OthelloBoard b = new OthelloBoard(Othello.DIMENSION);
        // Check initial position
        assertEquals(OthelloBoard.P1, b.get(3, 3), "Initial tokens P1");
        assertEquals(OthelloBoard.P1, b.get(4, 4), "Initial tokens P1");
        assertEquals(OthelloBoard.P2, b.get(3, 4), "Initial tokens P2");
        assertEquals(OthelloBoard.P2, b.get(4, 3), "Initial tokens P2");

        for (int row = 0; row < Othello.DIMENSION; row++) {
            for (int col = 0; col < Othello.DIMENSION; col++) {
                if ((row == 3 || row == 4) && (col == 3 || col == 4)) continue;
                assertEquals(OthelloBoard.EMPTY, b.get(row, col), "Initial empty spots");
            }
        }

    }

    @Test
    public void testGet() {
        // initialized board to OthelloBoard.DIMENSION
        int dim = Othello.DIMENSION;
        OthelloBoard b = new OthelloBoard(Othello.DIMENSION);
        assertEquals(OthelloBoard.EMPTY, b.get(-7, 12), "Off board get");
        assertEquals(OthelloBoard.EMPTY, b.get(3, 11), "Off board get");
        assertEquals(OthelloBoard.EMPTY, b.get(11, 3), "Off board get");
        assertEquals(OthelloBoard.EMPTY, b.get(22, 22), "Off board get");
        assertEquals(OthelloBoard.EMPTY, b.get(0, dim), "Off board get");
        assertEquals(OthelloBoard.EMPTY, b.get(dim, 0), "Off board get");

        assertEquals(OthelloBoard.P1, b.get(3, 3), "On board get P1");
        assertEquals(OthelloBoard.P1, b.get(4, 4), "On board get P1");
        assertEquals(OthelloBoard.P2, b.get(3, 4), "On board get P2");
        assertEquals(OthelloBoard.P2, b.get(4, 3), "On board get P2");
    }

    @Test
    public void testGetDimension() {
        assertEquals(Othello.DIMENSION, board.getDimension());
    }

    @Test
    public void testOtherPlayer() {
        assertEquals(OthelloBoard.P2, OthelloBoard.otherPlayer(OthelloBoard.P1));
        assertEquals(OthelloBoard.P1, OthelloBoard.otherPlayer(OthelloBoard.P2));
        assertEquals(OthelloBoard.EMPTY, OthelloBoard.otherPlayer(OthelloBoard.EMPTY));
    }

    @Test
    public void testHasMove() {
        assertEquals(OthelloBoard.BOTH, board.hasMove());
    }

    @Test
    public void testMove() {
        // Check the scenario we setup in board...
        //   0 1 2 3 4 5 6 7
        //  +-+-+-+-+-+-+-+-+
        // 2| | | |O|X|X|X| |2
        //  +-+-+-+-+-+-+-+-+
        // 3| | | |O|O| | | |3
        //  +-+-+-+-+-+-+-+-+
        // 4| | | |O|X| | | |4
        //  +-+-+-+-+-+-+-+-+
        //   0 1 2 3 4 5 6 7
        //
        // X:4 O:4  X moves next
        assertEquals(OthelloBoard.EMPTY, board.get(2, 0));
        assertEquals(OthelloBoard.EMPTY, board.get(2, 1));
        assertEquals(OthelloBoard.EMPTY, board.get(2, 2));
        assertEquals(OthelloBoard.P2, board.get(2, 3));
        assertEquals(OthelloBoard.P1, board.get(2, 4));
        assertEquals(OthelloBoard.P1, board.get(2, 5));
        assertEquals(OthelloBoard.P1, board.get(2, 6));
        assertEquals(OthelloBoard.EMPTY, board.get(2, 7));

        String beforeMove = board.toString(); // To verify that the board has not changed
        assertFalse(board.move(2, 3, OthelloBoard.P1), "bad move spot occupied");
        assertTrue(beforeMove.equals(board.toString()), "board unchanged for bad move");
        assertFalse(board.move(2, 4, OthelloBoard.P1), "bad move spot occupied");
        assertTrue(beforeMove.equals(board.toString()), "board unchanged for bad move");

        assertFalse(board.move(4, 0, OthelloBoard.P1), "bad move no neighbours");
        assertTrue(beforeMove.equals(board.toString()), "board unchanged for bad move");
        assertFalse(board.move(3, 5, OthelloBoard.P1), "bad move no flips");
        assertTrue(beforeMove.equals(board.toString()), "board unchanged for bad move");

        // row: col: X makes move (2,2)
        assertTrue(board.move(2, 2, OthelloBoard.P1));
        //
        //   0 1 2 3 4 5 6 7
        //  +-+-+-+-+-+-+-+-+
        // 2| | |X|X|X|X|X| |2
        //  +-+-+-+-+-+-+-+-+
        // 3| | | |X|O| | | |3
        //  +-+-+-+-+-+-+-+-+
        // 4| | | |O|X| | | |4
        //  +-+-+-+-+-+-+-+-+
        //   0 1 2 3 4 5 6 7

        assertEquals(OthelloBoard.EMPTY, board.get(2, 0));
        assertEquals(OthelloBoard.EMPTY, board.get(2, 1));
        assertEquals(OthelloBoard.P1, board.get(2, 2));
        assertEquals(OthelloBoard.P1, board.get(2, 3));
        assertEquals(OthelloBoard.P1, board.get(2, 4));
        assertEquals(OthelloBoard.P1, board.get(2, 5));
        assertEquals(OthelloBoard.P1, board.get(2, 6));
        assertEquals(OthelloBoard.EMPTY, board.get(2, 7));

    }

    @Test
    public void testGetCount() {
        assertEquals(4, board.getCount(OthelloBoard.P1), "counting P1");
        assertEquals(4, board.getCount(OthelloBoard.P2), "counting P2");
        board.move(2, 2, OthelloBoard.P1);
        assertEquals(7, board.getCount(OthelloBoard.P1), "counting P1");
        assertEquals(2, board.getCount(OthelloBoard.P2), "counting P2");
    }

    @Test
    public void testAlternation1() {
        // From your setUp state, X plays (2,2) and you already assert row 2 flips.
        // This test additionally asserts the DIAGONAL flip (3,3) -> X
        // and that surrounding entries remain correct.
        assertTrue(board.move(2, 2, OthelloBoard.P1));

        // Diagonal down-right from (2,2): (3,3)=O bracketed by (2,2)=X and (4,4)=X → flips to X
        assertEquals(OthelloBoard.P1, board.get(3, 3), "diagonal piece should flip to X");
        // Anchor should remain X
        assertEquals(OthelloBoard.P1, board.get(4, 4), "anchor remains X");
        // Neighbor at (3,4) is still O per your expected board
        assertEquals(OthelloBoard.P2, board.get(3, 4), "adjacent column stays O");
    }

    @Test
    public void testAlternationInvalid() {
        String before = board.toString();

        // Out-of-bounds moves
        assertFalse(board.move(-1, 0, OthelloBoard.P1), "negative row is invalid");
        assertFalse(board.move(0, Othello.DIMENSION, OthelloBoard.P1), "col == dim is invalid");

        // Invalid player token should be rejected and not mutate the board
        assertFalse(board.move(2, 2, 'Z'), "invalid player token");

        // Board must be unchanged after invalid attempts
        assertEquals(before, board.toString(), "board unchanged after invalid inputs");
    }

    @Test
    public void flipUsingMove() {
        OthelloBoard b = new OthelloBoard(Othello.DIMENSION);

        // X at (3,5) is legal: to the left there’s O at (3,4) and X at (3,3)
        assertTrue(b.move(3, 5, OthelloBoard.P1));

        // New placement
        assertEquals(OthelloBoard.P1, b.get(3, 5));
        // Flipped
        assertEquals(OthelloBoard.P1, b.get(3, 4));
        // Anchor remains X
        assertEquals(OthelloBoard.P1, b.get(3, 3));
    }



}
