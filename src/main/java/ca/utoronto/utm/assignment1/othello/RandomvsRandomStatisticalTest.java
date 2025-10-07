package ca.utoronto.utm.assignment1.othello;

public class RandomvsRandomStatisticalTest {
    public static void main(String[] args) {
        int p1 = 4459, p2 = 5099; // from 10,000 games so probabilities
        // multiplied by 10,000 to get corresponding games
        int n = p1 + p2;  // only count games decisively won by either
        // player and ignore all ties
        double phat = p1 / (double) n; // Sample proportion of P1 wins among decisive games.
        double se = Math.sqrt(0.25 / n); // as stated in H0: p=0.5
        double z = (phat - 0.5) / se; // Z-test statistic for a two-sided test of p = 0.5
        System.out.printf("n=%d, SE=%.4f, z=%.2f%n", n, se, Math.abs(z));
        // print num games played, standard error upto 4 decimal places, and z-score
        if (Math.abs(z) > 1.96) {
            System.out.println("Ha supported!");
        } else {
            System.out.println("H0 supported!");
        }
    }
}
