import java.util.function.IntBinaryOperator;

/**
 * An immutable timesand: three values on top, one in the middle, three on the bottom.
 *
 * <pre>
 *   s t u
 *     w
 *   x y z
 * </pre>
 */
public final class Timesand {

    private static final int ROW_SIZE = 3;

    private final int[] top;
    private final int middle;
    private final int[] bottom;

    /**
     * Creates a timesand.
     *
     * @param top    the three top-row values
     * @param middle the middle value
     * @param bottom the three bottom-row values
     * @throws IllegalArgumentException if a row does not have exactly three values
     */
    public Timesand(int[] top, int middle, int[] bottom) {
        if (top == null || bottom == null
                || top.length != ROW_SIZE || bottom.length != ROW_SIZE) {
            throw new IllegalArgumentException("Top and bottom rows must have exactly 3 values");
        }
        this.top = top.clone();
        this.middle = middle;
        this.bottom = bottom.clone();
    }

    /** A timesand is symmetric if the top row is the reverse of the bottom row. */
    public boolean isSymmetric() {
        for (int i = 0; i < ROW_SIZE; i++) {
            if (top[i] != bottom[ROW_SIZE - 1 - i]) {
                return false;
            }
        }
        return true;
    }

    /** The sum of the absolute values of all seven elements. */
    public int magnitude() {
        int sum = Math.abs(middle);
        for (int i = 0; i < ROW_SIZE; i++) {
            sum += Math.abs(top[i]) + Math.abs(bottom[i]);
        }
        return sum;
    }

    public Timesand add(Timesand other) {
        return combine(other, (a, b) -> a + b);
    }

    public Timesand subtract(Timesand other) {
        return combine(other, (a, b) -> a - b);
    }

    public Timesand multiply(Timesand other) {
        return combine(other, (a, b) -> a * b);
    }

    /**
     * Element-wise integer division.
     *
     * @throws ArithmeticException if any element of {@code other} is zero
     */
    public Timesand divide(Timesand other) {
        return combine(other, (a, b) -> {
            if (b == 0) {
                throw new ArithmeticException("Division by zero in timesand division");
            }
            return a / b;
        });
    }

    /** Applies a binary operator pairwise at each position. */
    private Timesand combine(Timesand other, IntBinaryOperator op) {
        int[] newTop = new int[ROW_SIZE];
        int[] newBottom = new int[ROW_SIZE];
        for (int i = 0; i < ROW_SIZE; i++) {
            newTop[i] = op.applyAsInt(top[i], other.top[i]);
            newBottom[i] = op.applyAsInt(bottom[i], other.bottom[i]);
        }
        return new Timesand(newTop, op.applyAsInt(middle, other.middle), newBottom);
    }

    /** Renders the timesand on three lines, with the middle value under the centre column. */
    @Override
    public String toString() {
        int width = 1;
        for (int i = 0; i < ROW_SIZE; i++) {
            width = Math.max(width, Math.max(String.valueOf(top[i]).length(),
                    String.valueOf(bottom[i]).length()));
        }
        width = Math.max(width, String.valueOf(middle).length());
        String cell = "%" + width + "d";
        String row = String.join(" ", cell, cell, cell);
        String indent = " ".repeat(width + 1);
        return String.format(row, top[0], top[1], top[2]) + System.lineSeparator()
                + indent + String.format(cell, middle) + System.lineSeparator()
                + String.format(row, bottom[0], bottom[1], bottom[2]);
    }
}
