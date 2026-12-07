/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.task8_coloredtrominotiling1;

/**
 *
 * @author lenovo
 */
import java.util.ArrayList;

/**
 * Runs 3 fixed test cases directly (no input needed):
 *   1) n = 2, missing (0, 0)
 *   2) n = 3, missing (3, 5)
 *   3) n = 5, missing (16, 16)
 * Right click this file -> Run File.
 */
public class ThreeTestCases {

    public static void main(String[] args) {

        int[][] tests = {
            {2, 0, 0},
            {3, 3, 5},
            {5, 16, 16}
        };

        int passed = 0;

        for (int i = 0; i < tests.length; i++) {
            System.out.println("==================================================");
            System.out.println("TEST CASE " + (i + 1));
            System.out.println("==================================================");

            if (run(tests[i][0], tests[i][1], tests[i][2])) passed++;
        }

        System.out.println("==================================================");
        System.out.println("Summary: " + passed + " / " + tests.length + " test cases passed");
        System.out.println("==================================================");
    }

    static boolean run(int n, int missingRow, int missingCol) {

        int size = 1 << n;

        System.out.println("n = " + n);
        System.out.println("Board Size: " + size + " x " + size);
        System.out.println("Missing (row, col) = (" + missingRow + ", " + missingCol + ")");

        // Phase 1: Tiling (Divide and Conquer)
        Tiling tiling = new Tiling(size);
        tiling.tileBoard(0, 0, size, missingRow, missingCol);

        ArrayList<Tromino> tiles = tiling.getTiles();
        int[][] board = tiling.getBoard();

        // Phase 2: Coloring (Divide and Conquer)
        DCColoring coloring = new DCColoring(tiles, board);
        boolean colored = coloring.colorTiles(0);

        int expected = (size * size - 1) / 3;
        System.out.println("Expected Trominoes: " + expected);
        System.out.println("Actual Trominoes:   " + tiles.size());

        if (!colored) {
            System.out.println("Result: FAIL (no valid 3-coloring found)\n");
            return false;
        }

        // Colored board: B = Blue, Y = Yellow, G = Green, X = missing
        TrominoPrinter.printBoard(board, tiles, coloring);

        // Tromino details only for small boards
        if (tiles.size() <= 21) {
            TrominoPrinter.print(tiles, coloring);
        }

        boolean ok = validate(board, tiles, size, missingRow, missingCol, expected);
        System.out.println("Result: " + (ok ? "PASS" : "FAIL") + "\n");
        return ok;
    }

    static boolean validate(int[][] board, ArrayList<Tromino> tiles, int size,
                            int missingRow, int missingCol, int expected) {

        if (tiles.size() != expected) {
            System.out.println("  Check failed: wrong number of trominoes");
            return false;
        }

        // Missing square uncovered, every other square covered
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                int id = board[r][c];
                boolean isMissing = (r == missingRow && c == missingCol);
                if (isMissing && id != -1) {
                    System.out.println("  Check failed: missing square is covered");
                    return false;
                }
                if (!isMissing && (id < 0 || id >= tiles.size())) {
                    System.out.println("  Check failed: square (" + r + "," + c + ") not covered");
                    return false;
                }
            }
        }

        // Each tromino: 3 cells, L-shape (fits in a 2x2 block), no overlap, color in {0,1,2}
        for (Tromino t : tiles) {
            if (t.cells.size() != 3) {
                System.out.println("  Check failed: a tromino does not have 3 cells");
                return false;
            }
            int minR = Integer.MAX_VALUE, maxR = -1, minC = Integer.MAX_VALUE, maxC = -1;
            for (Cell cell : t.cells) {
                minR = Math.min(minR, cell.row);
                maxR = Math.max(maxR, cell.row);
                minC = Math.min(minC, cell.col);
                maxC = Math.max(maxC, cell.col);
                if (board[cell.row][cell.col] != t.id) {
                    System.out.println("  Check failed: overlapping trominoes");
                    return false;
                }
            }
            if (maxR - minR != 1 || maxC - minC != 1) {
                System.out.println("  Check failed: a tromino is not L-shaped");
                return false;
            }
            if (t.color < 0 || t.color > 2) {
                System.out.println("  Check failed: invalid color");
                return false;
            }
        }

        // Touching trominoes must have different colors
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                int a = board[r][c];
                if (a == -1) continue;
                if (r + 1 < size) {
                    int b = board[r + 1][c];
                    if (b != -1 && a != b && tiles.get(a).color == tiles.get(b).color) {
                        System.out.println("  Check failed: touching trominoes share a color");
                        return false;
                    }
                }
                if (c + 1 < size) {
                    int b = board[r][c + 1];
                    if (b != -1 && a != b && tiles.get(a).color == tiles.get(b).color) {
                        System.out.println("  Check failed: touching trominoes share a color");
                        return false;
                    }
                }
            }
        }
        return true;
    }
}