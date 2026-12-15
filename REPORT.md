# CS201 Assignment: Timesands

## 1. Project Context & Overview

### Problem Statement
Given a square integer matrix read from a file, find every *timesand* (a 3-row pattern with three cells on top, one in the centre, three on the bottom), classify each as symmetric or asymmetric, select the one with the largest magnitude in each category, and print their sum, difference and product.

### Functional Requirements
- Read the file name from the command line; parse `n` and an `n x n` matrix.
- Enumerate all (overlapping) timesands.
- Symmetric: top row equals the reverse of the bottom row.
- Magnitude: sum of absolute values of the 7 elements.
- Output the count, the largest asymmetric (A) and symmetric (S) timesands, and S + A, S - A, S * A (element-wise).

### Non-Functional Requirements
- Never print a stack trace; show clear messages instead.
- Separation of concerns: data entity, parsing, business logic, CLI.
- Follow Java conventions and document public members.

## 2. Technical Design & Implementation

### Solution Approach
Every timesand is a 3x3 window of the matrix, so an `n x n` matrix has `(n-2)^2` of them (none when `n < 3`). For a window at (r, c), the top row is `m[r][c..c+2]`, the middle is `m[r+1][c+1]` and the bottom row is `m[r+2][c..c+2]`. A single pass over all windows tracks the best magnitude per category: O(n^2) time. Ties keep the first timesand found (row-major order).

### Class Breakdown
| Class | Responsibility |
|---|---|
| `Timesand` | Immutable entity: symmetry, magnitude, element-wise add/subtract/multiply/divide, formatting |
| `MatrixReader` | Reads and validates the data file |
| `InvalidMatrixException` | Checked exception for malformed data |
| `TimesandFinder` | Extracts all timesands and finds the largest per category |
| `Main` | CLI: argument handling, printing, error reporting |

## 3. Verification

### Test Cases
| Input | Expected |
|---|---|
| `data/sample.txt` (assignment example, 5x5) | 9 timesands; largest asymmetric printed; no symmetric one, so operations are skipped with a message |
| `data/both.txt` (4x4) | 4 timesands; both categories present, three operations printed |
| `data/only_symmetric.txt` (3x3) | 1 timesand; no asymmetric one, operations skipped |
| matrix smaller than 3x3 | 0 timesands, "(none found)" for both |

### Error Handling
| Situation | Behaviour |
|---|---|
| No / extra arguments | Usage message |
| File missing or unreadable | "File not found" / "Could not read the file" |
| Empty file, bad `n`, too few rows | `InvalidMatrixException` with explanation |
| Wrong number of values in a row, non-integer token | Message including the line number |
| Missing symmetric or asymmetric timesand | Operations skipped with an explanation |

## 4. Conclusion

### Achievements
All required functionality, clean layering, and defensive error handling.

### Pain Points
The sample output in the assignment text has inconsistent labels (A, B, C), so the labels S and A were used consistently. The count in the sample output (4) does not match the 5x5 sample data (9), so it was treated as illustrative.

### Future Work
Unit tests with JUnit, optional input range validation (|m_ij| <= 1000), reporting the position of each timesand.



