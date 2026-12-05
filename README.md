# Task 6 – Killing Squares

**Technique:** Dynamic Programming (bottom-up tabulation)
**Language:** Java (NetBeans project, package `com.mycompany.killing_squares`)
**Author:** Jana Ahmed Kassem – ID 2300914 – Design and Analysis of Algorithms, Algorithm Project

---

## 1. Problem

An `n × n` board is built from toothpicks that outline the unit squares.
Remove as few toothpicks as possible so that the boundary of **every square of every size**
is broken, not only the unit squares (a `k × k` square is broken when at least one of the
`4k` toothpicks on its perimeter is removed).

```
Function: breakAllSquares(n: int) -> removedToothpicks: (row, col)[]
```

The answer for `n = 3` (gaps are the removed toothpicks):

```
+---+   +---+
|   |       |
+   +   +---+
|   |   |   |
+---+---+   +
|       |   |
+---+---+---+
```

---

## 2. Idea of the solution

The solution follows the recursive algorithm for puzzle 144 *Killing Squares* in
Levitin & Levitin, *Algorithmic Puzzles*.

1. **Peel the frame.** Take the outer ring of cells (width 1) of the `m × m` board.
2. **Pair into dominoes.** Walk the ring counterclockwise from the top-left cell (the order returned by `ringCells`) and pair consecutive entries in the ring list: `(ring[0], ring[1])`, `(ring[2], ring[3])`, and so on. These pairs are neighbouring cells, not toothpick coordinates.
3. **Remove the shared toothpick** of every domino. Removing the shared toothpick breaks the unit squares in both neighbouring cells, because that toothpick is part of the boundary of each cell.
4. **Handle the last domino specially.** For the last domino, skip its shared toothpick and remove the **second horizontal toothpick on the top side** of the board instead. This is the special removal in the book's construction. The frame therefore needs exactly `2m − 2` removals: `2m − 3` shared toothpicks and one special toothpick.
5. **Recurse inside.** The `(m − 2) × (m − 2)` board inside the frame is solved the same way.

### Why it is dynamic programming

The solution for size `m` is built from the solution for size `m − 2` plus the removals required for the outer frame.

```
dp[m] = dp[m - 2] + (2m - 2)        for m >= 4
dp[1] = 1,  dp[2] = 3,  dp[3] = 6   (base cases)
```

The ring has `4m − 4` cells, i.e. `2m − 2` dominoes. Every domino adds one removal, except the last
one, which is replaced by the special removal, so a frame always adds exactly `2m − 2` toothpicks.

Because the step goes `m − 2 → m`, odd and even sizes are two separate chains, and each needs its
own start. That is why `1, 2, 3` are set by hand (`BASE`) and the frame step is used only from `m = 4`.

The table is filled **bottom-up** (no recursion), and the actual toothpicks are built next to the
counts in a second table, `solution[m]`.

### Why this is the minimum

A checkerboard colouring gives a lower bound. Every unit square must lose at least one side, and a
toothpick touches at most one dark cell, so one removed toothpick can account for at most one dark
cell. Taking dark as the larger colour class (`⌈n²/2⌉` cells), at least `⌈n²/2⌉` removals are needed
to break all unit squares.

However, this lower bound alone does not give the additional removal needed to break the largest
square; that requires a further argument. The complete optimality proof, including the odd-sized
boards, is given in Levitin & Levitin, solution 144, and Gardner, *The Colossal Book of Short
Puzzles and Problems*, Problem 1.20.

```
K(n) = ⌈n² / 2⌉ + 1      for n > 1        (K(1) = 1)
```

---

## 3. Coordinates

Every toothpick is stored as one `(row, col)` pair on a grid **twice as fine** as the board
(doubled, 0-indexed coordinates):

| Toothpick | Stored as | Pattern |
|---|---|---|
| Horizontal, from point `(i, j)` to `(i, j+1)` | `(2i, 2j + 1)` | even row, odd column |
| Vertical, from point `(i, j)` to `(i+1, j)` | `(2i + 1, 2j)` | odd row, even column |

Example: `(0, 3)` is the top side, right half, between points `(0,1)` and `(0,2)`.

Ring cells are ordinary cell positions `(r, c)` and are stored in the same `Coordinate` class.

---

## 4. Implementation

### Project files

| File | Role |
|---|---|
| `Coordinate.java` | A `(row, col)` pair. Used for toothpicks and for ring cells. |
| `Result.java` | Bundles the answer with both DP tables. |
| `Killing_Squares.java` | The algorithm: base cases, ring, frame, DP. |
| `Main2.java` | Console output: count, toothpicks, `dp` table, `solution` table. |
| `Main.java` | Swing window that draws the board (visualisation only). |

### Classes

**`Coordinate`** – fields `row`, `col`; `toString()` prints `(row, col)`.

**`Result`** – three fields:

| Field | Type | Meaning |
|---|---|---|
| `removedToothpicks` | `List<Coordinate>` | the answer for the requested `n` |
| `dp` | `int[]` | minimum number of removals for every size `m` |
| `solution` | `List<List<Coordinate>>` | the actual toothpicks for every size `m` |

### Functions in `Killing_Squares`

| Function | What it does |
|---|---|
| `BASE` | Static map with the hand-built minimum solutions for `n = 1, 2, 3`. |
| `ringCells(k, m)` | Border cells of the `m × m` board starting at `(k, k)`, counterclockwise from the top-left: left column ↓, bottom row →, right column ↑, top row ←. Returns `4m − 4` cells. |
| `sharedToothpick(a, b)` | Toothpick shared by two neighbouring cells. Same row → vertical `(2·r1 + 1, 2·max(c1, c2))`; stacked → horizontal `(2·max(r1, r2), 2·c1 + 1)`. |
| `frameRemovals(k, m)` | Removals of one frame: `sharedToothpick(ring[i], ring[i+1])` for `i = 0, 2, …, size − 4`, plus the special toothpick `(2k, 2k + 3)`. Returns `2m − 2` toothpicks. |
| `breakAllSquaresCode(n)` | The DP. Fills `dp` and `solution` bottom-up and returns a `Result`. |
| `breakAllSquares(n)` | The required function. Returns only `removedToothpicks`. |

---

## 5. Worked example: n = 4

`dp[4] = dp[2] + 2·4 − 2 = 3 + 6 = 9`

Inner board (`solution[2]` shifted by `+2`): `(2, 5), (4, 3), (4, 5)`

Frame of the `4 × 4` board, ring of 12 cells, 6 removals:

| Ring pair | Shared toothpick |
|---|---|
| `(0,0)` – `(1,0)` | `(2, 1)` |
| `(2,0)` – `(3,0)` | `(6, 1)` |
| `(3,1)` – `(3,2)` | `(7, 4)` |
| `(3,3)` – `(2,3)` | `(6, 7)` |
| `(1,3)` – `(0,3)` | `(2, 7)` |
| `(0,2)` – `(0,1)` (last, skipped) | special `(0, 3)` |

Result:

```
+---+   +---+---+
|   |   |   |   |
+   +---+   +   +
|   |   |   |   |
+---+   +   +---+
|   |   |   |   |
+   +---+---+   +
|   |       |   |
+---+---+---+---+
```

More results:

```
n = 5 (14 removed)               n = 6 (19 removed)

+---+   +---+---+---+            +---+   +---+---+---+---+
|   |   |   |       |            |   |   |   |       |   |
+   +---+   +---+---+            +   +---+   +---+---+   +
|   |   |       |   |            |   |   |   |   |   |   |
+---+   +   +---+   +            +---+   +---+   +   +---+
|   |   |   |   |   |            |   |   |   |   |   |   |
+   +---+---+   +---+            +   +---+   +   +---+   +
|   |       |   |   |            |   |   |   |   |   |   |
+---+---+---+---+   +            +---+   +---+---+   +---+
|       |       |   |            |   |   |       |   |   |
+---+---+---+---+---+            +   +---+---+---+---+   +
                                 |   |       |       |   |
                                 +---+---+---+---+---+---+
```

---

## 6. Results

| 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 |
|---|---|---|---|---|---|---|---|
| 1 | 3 | 6 | 9 | 14| 19| 26| 33|
| 1 | 3 | 6 | 9 | 14| 19| 26| 33|

Sample console output (`Main2`, `n = 4`):

```
Minimum removals: 9
Removed toothpicks: [(2, 5), (4, 3), (4, 5), (2, 1), (6, 1), (7, 4), (6, 7), (2, 7), (0, 3)]
```

---

## 7. Complexity

| | Cost | Why |
|---|---|---|
| Time | `Θ(n³)` | For every `m = 4 … n`, `solution[m−2]` (`O(m²)` toothpicks) is copied and shifted, the frame costs `O(m)`, `dp[m]` costs `O(1)`. `Σ O(m²) = Θ(n³)`. |
| Space | `Θ(n³)` | The `solution` table keeps a list of `O(m²)` toothpicks for every size `m`. `dp` is only `O(n)`. |

Keeping only the previous two solutions reduces the space complexity to `Θ(n²)`.

---

## 8. How to run

In NetBeans, open the project and run `Main2` or `Main`. Change `int n = 7;` in `Main2.java` to
try another size.

### About `Main` and `Main2`

- **`Main2`** prints the minimum, the removed toothpicks, `dp[m]` and `solution[m]` for every size.
- **`Main`** only helps to see the result. It opens a window with a spinner for `n` (1–30).
  Remaining toothpicks are drawn as wooden sticks, removed ones as dashed red lines, and the toolbar
  shows `n`, the number removed and the formula value.

### Video Link explaning the project  
https://drive.google.com/file/d/1bon2P2XanD6cdLP60rHxQ5XwrPaBUbom/view?usp=sharing
---

## 9. References

1. Anany Levitin and Maria Levitin, *Algorithmic Puzzles*, Oxford University Press, 2011 – Puzzle 144, *Killing Squares*.
2. Martin Gardner, *The Colossal Book of Short Puzzles and Problems* – Problem 1.20 (the puzzle is credited to Sam Loyd; first published in *Scientific American*, November 1965).
