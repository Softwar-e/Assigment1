import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Business logic: locates timesands in a matrix and selects the largest ones. */
public final class TimesandFinder {

    private static final int WINDOW = 3;

    private TimesandFinder() {
    }

    /**
     * Extracts every (possibly overlapping) timesand from the matrix.
     * Matrices smaller than 3x3 contain none.
     */
    public static List<Timesand> findAll(int[][] m) {
        List<Timesand> result = new ArrayList<>();
        int n = m.length;
        for (int r = 0; r + WINDOW <= n; r++) {
            for (int c = 0; c + WINDOW <= n; c++) {
                int[] top = {m[r][c], m[r][c + 1], m[r][c + 2]};
                int[] bottom = {m[r + 2][c], m[r + 2][c + 1], m[r + 2][c + 2]};
                result.add(new Timesand(top, m[r + 1][c + 1], bottom));
            }
        }
        return result;
    }

    /**
     * Returns the timesand with the largest magnitude among those whose symmetry
     * matches {@code symmetric}. On ties the first one found (row-major) wins.
     */
    public static Optional<Timesand> findLargest(List<Timesand> all, boolean symmetric) {
        Timesand best = null;
        for (Timesand t : all) {
            if (t.isSymmetric() == symmetric
                    && (best == null || t.magnitude() > best.magnitude())) {
                best = t;
            }
        }
        return Optional.ofNullable(best);
    }
}
