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

public class TestCases_checks_only {

    static class TestInput {
        int n;
        int missingRow;
        int missingCol;

        TestInput(int n, int row, int col) {
            this.n = n;
            this.missingRow = row;
            this.missingCol = col;
        }
    }

    public static void main(String[] args) {

        TestInput[] tests = {
            new TestInput(2, 0, 0),     // smallest board (4x4), corner
            new TestInput(3, 3, 5),     // 8x8, inside
            new TestInput(4, 7, 9),     // 16x16, inside
            new TestInput(3, 7, 7),     // 8x8, opposite corner
            new TestInput(5, 16, 16),   // 32x32, near the center
            new TestInput(6, 0, 63),    // 64x64, top-right corner
            new TestInput(8, 100, 200), // 256x256
            new TestInput(10, 512, 512) // 1024x1024 (349,525 trominoes)
        };

        for (int i = 0; i < tests.length; i++) {

            System.out.println("\n======================");
            System.out.println("TEST CASE " + (i + 1));
            System.out.println("======================");

            runTest(tests[i]);
        }
    }

    static void runTest(TestInput test) {

        int size = 1 << test.n;

        System.out.println("Board Size: " + size + " x " + size);
        System.out.println("Missing Row: " + test.missingRow);
        System.out.println("Missing Col: " + test.missingCol);

        // Step 1: Perform Tiling
        Tiling tiling = new Tiling(size);

        tiling.tileBoard(
            0, 0, size,
            test.missingRow,
            test.missingCol
        );

        ArrayList<Tromino> tiles = tiling.getTiles();

        int[][] board = tiling.getBoard();

        int expected = (size * size - 1) / 3;

        System.out.println("Expected Tiles: " + expected);
        System.out.println("Actual Tiles: " + tiles.size());

        // Step 2: Check number of tiles
        if (tiles.size() != expected) {
            System.out.println("FAIL: Incorrect number of tiles.");
            return;
        }

        // Step 3: Perform Coloring
        DCColoring coloring = new DCColoring(tiles, board);

        if (!coloring.colorTiles(0)) {
            System.out.println("FAIL: 3-coloring not found.");
            return;
        }

        // Step 4: Validate results
        if (validate(board, tiles, test, size)) {
            System.out.println("PASS: All checks completed.");
        } else {
            System.out.println("FAIL: Validation error.");
        }
    }

    static boolean validate(
        int[][] board,
        ArrayList<Tromino> tiles,
        TestInput test,
        int size
    ) {

        // Check missing square and board coverage
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {

                int id = board[r][c];

                if (r == test.missingRow &&
                    c == test.missingCol) {

                    if (id != -1) return false;

                } else {

                    if (id < 0 || id >= tiles.size()) {
                        return false;
                    }
                }
            }
        }

        // Check every Tromino
        for (Tromino t : tiles) {

            if (t.cells.size() != 3) {
                return false;
            }

            // Check L-shape: the 3 cells must fit in one 2x2 square
            int minR = Integer.MAX_VALUE, maxR = -1, minC = Integer.MAX_VALUE, maxC = -1;
            for (Cell cell : t.cells) {
                minR = Math.min(minR, cell.row); maxR = Math.max(maxR, cell.row);
                minC = Math.min(minC, cell.col); maxC = Math.max(maxC, cell.col);
                if (board[cell.row][cell.col] != t.id) return false;  // no overlap
            }
            if (maxR - minR != 1 || maxC - minC != 1) return false;

            // Check that only three colors are used
            if (t.color < 0 || t.color > 2) {
                return false;
            }
        }

        // Check adjacent Trominoes have different colors
        int[] dr = {0, 1};
        int[] dc = {1, 0};

        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {

                int id1 = board[r][c];

                if (id1 == -1) continue;

                for (int k = 0; k < 2; k++) {

                    int nr = r + dr[k];
                    int nc = c + dc[k];

                    if (nr < size && nc < size) {

                        int id2 = board[nr][nc];

                        if (id2 != -1 && id1 != id2) {

                            if (tiles.get(id1).color ==
                                tiles.get(id2).color) {

                                return false;
                            }
                        }
                    }
                }
            }
        }

        return true;
    }
}

