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

public class TrominoPrinter {

    public static void print(
        ArrayList<Tromino> tiles,
        DCColoring coloring
    ) {

        System.out.println("\nTromino Results:");

        for (Tromino t : tiles) {

            System.out.println(
                "Tromino " + (t.id + 1) +
                " - Color: " + coloring.getColor(t.color)
            );

            for (Cell cell : t.cells) {

                System.out.println(
                    "Row: " + cell.row +
                    ", Col: " + cell.col
                );
            }

            System.out.println();
        }
    }

    // Visual grid: B / Y / G per cell, X for the missing square
    public static void printBoard(int[][] board,
                                  ArrayList<Tromino> tiles,
                                  DCColoring coloring) {
        System.out.println("\nColored Board (B=Blue, Y=Yellow, G=Green, X=missing):");
        for (int r = 0; r < board.length; r++) {
            StringBuilder sb = new StringBuilder();
            for (int c = 0; c < board.length; c++) {
                int id = board[r][c];
                sb.append(id == -1 ? 'X' : coloring.getColor(tiles.get(id).color).charAt(0)).append(' ');
            }
            System.out.println(sb);
        }
    }
}