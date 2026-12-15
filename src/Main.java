import java.io.IOException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

/** Command line interface: {@code java Main path/to/datafile}. */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Usage: java Main <path/to/datafile>");
            System.exit(1);
        }
        try {
            run(Path.of(args[0]));
        } catch (NoSuchFileException e) {
            fail("File not found: " + e.getFile());
        } catch (IOException e) {
            fail("Could not read the file: " + e.getMessage());
        } catch (InvalidMatrixException e) {
            fail("Invalid data file: " + e.getMessage());
        } catch (RuntimeException e) {
            fail("Unexpected error: " + e.getMessage());
        }
    }

    private static void run(Path file) throws IOException, InvalidMatrixException {
        int[][] matrix = MatrixReader.read(file);
        List<Timesand> all = TimesandFinder.findAll(matrix);
        System.out.println("found " + all.size() + " timesands");

        Optional<Timesand> asymmetric = TimesandFinder.findLargest(all, false);
        Optional<Timesand> symmetric = TimesandFinder.findLargest(all, true);

        print("largest asymmetric timesand A is", asymmetric);
        print("largest symmetric timesand S is", symmetric);

        if (asymmetric.isEmpty() || symmetric.isEmpty()) {
            System.out.println("Operations skipped: both a symmetric and an asymmetric timesand are required.");
            return;
        }
        Timesand s = symmetric.get();
        Timesand a = asymmetric.get();
        print("S + A is", Optional.of(s.add(a)));
        print("S - A is", Optional.of(s.subtract(a)));
        print("S * A is", Optional.of(s.multiply(a)));
    }

    private static void print(String title, Optional<Timesand> timesand) {
        System.out.println(title);
        System.out.println(timesand.map(Timesand::toString).orElse("(none found)"));
    }

    private static void fail(String message) {
        System.err.println("Error: " + message);
        System.exit(1);
    }
}
