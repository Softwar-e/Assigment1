import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/** Reads a square integer matrix from a text file. */
public final class MatrixReader {

    private MatrixReader() {
    }

    /**
     * Reads the matrix stored at {@code path}.
     * The first line holds n, followed by n rows of n space-separated integers.
     *
     * @throws IOException            if the file cannot be read
     * @throws InvalidMatrixException if the content does not match the expected format
     */
    public static int[][] read(Path path) throws IOException, InvalidMatrixException {
        List<String> lines = Files.readAllLines(path);
        int next = skipBlank(lines, 0);
        if (next >= lines.size()) {
            throw new InvalidMatrixException("The file is empty");
        }

        int n = parseSize(lines.get(next).trim());
        next++;

        int[][] matrix = new int[n][];
        for (int i = 0; i < n; i++) {
            next = skipBlank(lines, next);
            if (next >= lines.size()) {
                throw new InvalidMatrixException(
                        "Expected " + n + " rows but found only " + i);
            }
            matrix[i] = parseRow(lines.get(next).trim(), n, next + 1);
            next++;
        }
        return matrix;
    }

    private static int skipBlank(List<String> lines, int from) {
        int i = from;
        while (i < lines.size() && lines.get(i).isBlank()) {
            i++;
        }
        return i;
    }

    private static int parseSize(String text) throws InvalidMatrixException {
        try {
            int n = Integer.parseInt(text);
            if (n <= 0) {
                throw new InvalidMatrixException("Matrix size must be positive, got " + n);
            }
            return n;
        } catch (NumberFormatException e) {
            throw new InvalidMatrixException("First line must be a single integer, got '" + text + "'", e);
        }
    }

    private static int[] parseRow(String line, int n, int lineNumber) throws InvalidMatrixException {
        String[] tokens = line.split("\\s+");
        if (tokens.length != n) {
            throw new InvalidMatrixException("Line " + lineNumber + " has " + tokens.length
                    + " values, expected " + n);
        }
        int[] row = new int[n];
        for (int j = 0; j < n; j++) {
            try {
                row[j] = Integer.parseInt(tokens[j]);
            } catch (NumberFormatException e) {
                throw new InvalidMatrixException("Line " + lineNumber + ": '" + tokens[j]
                        + "' is not a valid integer", e);
            }
        }
        return row;
    }
}
