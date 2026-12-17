# Matrix and Search Java

Java practice implementations covering binary search bounds (`LowerBound.java`) and 2D matrix operations (`ReverseMatrix.java`, `TransposeMatrix.java`, `diagonals.java`).

## Repository Structure

| File | Description |
| :--- | :--- |
| `LowerBound.java` | Finds the lower bound, upper bound, and occurrence count of a target in a sorted array using binary search (`O(log n)`). |
| `ReverseMatrix.java` | Reverses elements in a matrix. |
| `TransposeMatrix.java` | Computes the transpose of a matrix by swapping rows and columns. |
| `diagonals.java` | Extracts and prints diagonal elements of a matrix. |

## Lower Bound, Upper Bound & Count Example

For a sorted array and target value:

- **Lower Bound (`arr[mid] >= target`):** First index where the element is greater than or equal to `target`.
- **Upper Bound (`arr[mid] > target`):** First index where the element is strictly greater than `target`.
- **Occurrence Count:** `upperBound - lowerBound`

### Sample Input & Output

- **Array:** `{1, 3, 3, 3, 3, 5, 7, 9}`
- **Target:** `3`
- **Lower Bound index:** `1`
- **Upper Bound index:** `5`
- **Count:** `4`

## How to Run

Compile and run any Java file from your project root:

```bash
javac -d . *.java
java com.Matrix.LowerBound
