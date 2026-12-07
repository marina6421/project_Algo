/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.task8_coloredtrominotiling1;

/**
 *
 * @author lenovo
 */
import java.util.*;

public class Tiling {

    int[][] board;
    ArrayList<Tromino> tiles = new ArrayList<>();

    public Tiling(int size) {
        board = new int[size][size];

        for (int[] row : board) {
            Arrays.fill(row, -1);
        }
    }

    private void addTromino(Cell a, Cell b, Cell c) {

        Tromino t = new Tromino(tiles.size());

        t.addCell(a);
        t.addCell(b);
        t.addCell(c);

        tiles.add(t);

        for (Cell cell : t.cells) {
            board[cell.row][cell.col] = t.id;
        }
    }

    public void tileBoard(int top, int left, int size,
                          int missingRow, int missingCol) {

        // Base Case
        if (size == 2) {

            ArrayList<Cell> cells = new ArrayList<>();

            for (int r = top; r < top + 2; r++) {
                for (int c = left; c < left + 2; c++) {

                    if (r != missingRow || c != missingCol) {
                        cells.add(new Cell(r, c));
                    }
                }
            }

            addTromino(cells.get(0),
                       cells.get(1),
                       cells.get(2));

            return;
        }

        int half = size / 2;

        int missingQuadrant;

        if (missingRow < top + half) {
            missingQuadrant =
                (missingCol < left + half) ? 0 : 1;
        } else {
            missingQuadrant =
                (missingCol < left + half) ? 2 : 3;
        }

        Cell[] center = {
            new Cell(top + half - 1, left + half - 1),
            new Cell(top + half - 1, left + half),
            new Cell(top + half, left + half - 1),
            new Cell(top + half, left + half)
        };

        ArrayList<Cell> centralCells = new ArrayList<>();

        for (int q = 0; q < 4; q++) {
            if (q != missingQuadrant) {
                centralCells.add(center[q]);
            }
        }

        addTromino(
            centralCells.get(0),
            centralCells.get(1),
            centralCells.get(2)
        );

        int[] rowOffset = {0, 0, half, half};
        int[] colOffset = {0, half, 0, half};

        for (int q = 0; q < 4; q++) {

            int newMissingRow;
            int newMissingCol;

            if (q == missingQuadrant) {
                newMissingRow = missingRow;
                newMissingCol = missingCol;
            } else {
                newMissingRow = center[q].row;
                newMissingCol = center[q].col;
            }

            tileBoard(
                top + rowOffset[q],
                left + colOffset[q],
                half,
                newMissingRow,
                newMissingCol
            );
        }
    }

    public int[][] getBoard() {
        return board;
    }

    public ArrayList<Tromino> getTiles() {
        return tiles;
    }
}

